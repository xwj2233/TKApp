const fs = require("fs");
const http = require("http");
const path = require("path");
const crypto = require("crypto");
const { execFileSync } = require("child_process");
const { URL } = require("url");
const assistantApi = require("./localAssistantApi");

const rootDir = __dirname;
const port = Number(process.env.PORT || 5177);
const dbConfig = {
  host: process.env.FUSHENG_DB_HOST || "127.0.0.1",
  port: Number(process.env.FUSHENG_DB_PORT || 3308),
  user: process.env.FUSHENG_DB_USER || "root",
  password: process.env.FUSHENG_DB_PASSWORD || process.env.MYSQL_PWD || "",
  database: process.env.FUSHENG_DB_NAME || "fusheng_community",
};
let authSchemaReady = false;
let userDataSchemaReady = false;

const mimeTypes = {
  ".html": "text/html; charset=utf-8",
  ".js": "text/javascript; charset=utf-8",
  ".css": "text/css; charset=utf-8",
  ".json": "application/json; charset=utf-8",
  ".png": "image/png",
  ".jpg": "image/jpeg",
  ".jpeg": "image/jpeg",
  ".webp": "image/webp",
  ".svg": "image/svg+xml",
  ".ico": "image/x-icon",
};

function sendStatic(request, response) {
  const url = new URL(request.url, `http://${request.headers.host || "localhost"}`);
  const cleanPath = decodeURIComponent(url.pathname).replace(/^\/+/, "");
  const filePath = path.resolve(rootDir, cleanPath || "index.html");
  if (!filePath.startsWith(rootDir)) {
    response.writeHead(403);
    response.end("Forbidden");
    return;
  }
  const finalPath = fs.existsSync(filePath) && fs.statSync(filePath).isDirectory()
    ? path.join(filePath, "index.html")
    : filePath;
  fs.readFile(finalPath, (error, data) => {
    if (error) {
      if (path.extname(finalPath)) {
        response.writeHead(404, { "Content-Type": "text/plain; charset=utf-8", "Cache-Control": "no-store" });
        response.end("Not found");
        return;
      }
      fs.readFile(path.join(rootDir, "index.html"), (indexError, indexData) => {
        if (indexError) {
          response.writeHead(404);
          response.end("Not found");
          return;
        }
        response.writeHead(200, { "Content-Type": "text/html; charset=utf-8", "Cache-Control": "no-store" });
        response.end(indexData);
      });
      return;
    }
    response.writeHead(200, {
      "Content-Type": mimeTypes[path.extname(finalPath).toLowerCase()] || "application/octet-stream",
      "Cache-Control": "no-store",
    });
    response.end(data);
  });
}

function sendOfflineEndpoint(response) {
  response.writeHead(410, {
    "Content-Type": "application/json; charset=utf-8",
    "Cache-Control": "no-store",
    "Access-Control-Allow-Origin": "*",
  });
  response.end(JSON.stringify({
    success: false,
    error: "offline_local_mode",
    message: "本站已切换为本地自给模式，不再代理原站接口。",
  }));
}

function sendJson(response, status, payload) {
  response.writeHead(status, {
    "Content-Type": "application/json; charset=utf-8",
    "Cache-Control": "no-store",
    "Access-Control-Allow-Origin": "*",
  });
  response.end(JSON.stringify(payload));
}

function readJsonBody(request) {
  return new Promise((resolve, reject) => {
    let body = "";
    request.on("data", (chunk) => {
      body += chunk;
      if (body.length > 1024 * 1024) {
        reject(new Error("request_body_too_large"));
        request.destroy();
      }
    });
    request.on("end", () => {
      if (!body.trim()) {
        resolve({});
        return;
      }
      try {
        resolve(JSON.parse(body));
      } catch (error) {
        reject(new Error("invalid_json_body"));
      }
    });
    request.on("error", reject);
  });
}

function sqlIdentifier(value) {
  return `\`${String(value).replace(/`/g, "``")}\``;
}

function sqlValue(value) {
  if (value === null || value === undefined) return "NULL";
  return `'${String(value).replace(/\\/g, "\\\\").replace(/'/g, "''")}'`;
}

function runMysql(sql, useDatabase = true) {
  if (!dbConfig.password) {
    throw new Error("database_password_missing");
  }
  const args = [
    "--protocol=tcp",
    "-h",
    dbConfig.host,
    "-P",
    String(dbConfig.port),
    "-u",
    dbConfig.user,
    "--default-character-set=utf8mb4",
    "--batch",
    "--raw",
    "--skip-column-names",
  ];
  if (useDatabase) {
    args.push(dbConfig.database);
  }
  return execFileSync("mysql", args, {
    input: sql,
    encoding: "utf8",
    env: { ...process.env, MYSQL_PWD: dbConfig.password },
    windowsHide: true,
    stdio: ["pipe", "pipe", "pipe"],
  }).trim();
}

function ensureAuthSchema() {
  if (authSchemaReady) return;
  runMysql(
    `CREATE DATABASE IF NOT EXISTS ${sqlIdentifier(dbConfig.database)}
      CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;`,
    false
  );
  runMysql(`
    CREATE TABLE IF NOT EXISTS users (
      id VARCHAR(36) PRIMARY KEY,
      account VARCHAR(24) NOT NULL UNIQUE,
      nickname VARCHAR(16) NOT NULL,
      password_hash VARCHAR(128) NOT NULL,
      salt VARCHAR(64) NOT NULL,
      level INT NOT NULL DEFAULT 1,
      experience INT NOT NULL DEFAULT 0,
      next_level_experience INT NOT NULL DEFAULT 100,
      liked_count INT NOT NULL DEFAULT 0,
      following_count INT NOT NULL DEFAULT 0,
      followers_count INT NOT NULL DEFAULT 0,
      status VARCHAR(16) NOT NULL DEFAULT '正常',
      bio VARCHAR(128) NOT NULL DEFAULT '浮生社区用户',
      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
      updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  authSchemaReady = true;
}

function ensureUserDataSchema() {
  if (userDataSchemaReady) return;
  ensureAuthSchema();
  runMysql(`
    CREATE TABLE IF NOT EXISTS user_posts (
      id VARCHAR(36) PRIMARY KEY,
      user_id VARCHAR(36) NOT NULL,
      title VARCHAR(96) NOT NULL,
      content TEXT NOT NULL,
      topic VARCHAR(32) NOT NULL DEFAULT '社区',
      likes INT NOT NULL DEFAULT 0,
      comments INT NOT NULL DEFAULT 0,
      is_pinned TINYINT(1) NOT NULL DEFAULT 0,
      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
      INDEX idx_user_posts_user_id (user_id),
      CONSTRAINT fk_user_posts_user_id FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  runMysql(`
    CREATE TABLE IF NOT EXISTS user_favorites (
      id VARCHAR(36) PRIMARY KEY,
      user_id VARCHAR(36) NOT NULL,
      title VARCHAR(96) NOT NULL,
      type VARCHAR(24) NOT NULL,
      summary VARCHAR(160) NOT NULL DEFAULT '',
      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
      INDEX idx_user_favorites_user_id (user_id),
      CONSTRAINT fk_user_favorites_user_id FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  runMysql(`
    CREATE TABLE IF NOT EXISTS user_browsing_history (
      id VARCHAR(36) PRIMARY KEY,
      user_id VARCHAR(36) NOT NULL,
      title VARCHAR(96) NOT NULL,
      type VARCHAR(24) NOT NULL,
      summary VARCHAR(160) NOT NULL DEFAULT '',
      viewed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
      INDEX idx_user_history_user_id (user_id),
      CONSTRAINT fk_user_history_user_id FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  runMysql(`
    CREATE TABLE IF NOT EXISTS user_messages (
      id VARCHAR(36) PRIMARY KEY,
      user_id VARCHAR(36) NOT NULL,
      type VARCHAR(24) NOT NULL,
      title VARCHAR(96) NOT NULL,
      content VARCHAR(220) NOT NULL DEFAULT '',
      is_unread TINYINT(1) NOT NULL DEFAULT 1,
      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
      INDEX idx_user_messages_user_id (user_id),
      CONSTRAINT fk_user_messages_user_id FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  runMysql(`
    CREATE TABLE IF NOT EXISTS user_saved_teams (
      id VARCHAR(36) PRIMARY KEY,
      user_id VARCHAR(36) NOT NULL,
      team_name VARCHAR(64) NOT NULL,
      damage VARCHAR(32) NOT NULL DEFAULT '0',
      damage_value BIGINT NOT NULL DEFAULT 0,
      rounds VARCHAR(16) NOT NULL DEFAULT '',
      members_json JSON NOT NULL,
      action_rows_json JSON NOT NULL,
      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
      INDEX idx_user_teams_user_id (user_id),
      CONSTRAINT fk_user_teams_user_id FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  runMysql(`
    CREATE TABLE IF NOT EXISTS user_feedback (
      id VARCHAR(36) PRIMARY KEY,
      user_id VARCHAR(36) NOT NULL,
      type VARCHAR(24) NOT NULL,
      title VARCHAR(96) NOT NULL,
      content TEXT NOT NULL,
      status VARCHAR(24) NOT NULL DEFAULT '待处理',
      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
      INDEX idx_user_feedback_user_id (user_id),
      CONSTRAINT fk_user_feedback_user_id FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  runMysql(`
    CREATE TABLE IF NOT EXISTS post_categories (
      id VARCHAR(36) PRIMARY KEY,
      name VARCHAR(32) NOT NULL UNIQUE,
      sort_order INT NOT NULL DEFAULT 100,
      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
  `);
  ["阵容搭配", "活动情报", "招募记录", "攻略心得", "问题求助"].forEach((name, index) => {
    runMysql(`
      INSERT IGNORE INTO post_categories (id, name, sort_order)
      VALUES (${sqlValue(crypto.randomUUID())}, ${sqlValue(name)}, ${index + 1});
    `);
  });
  userDataSchemaReady = true;
}

function hashPassword(clientPasswordHash, salt) {
  return crypto.pbkdf2Sync(clientPasswordHash, salt, 120000, 32, "sha256").toString("hex");
}

function selectUserByAccount(account) {
  ensureAuthSchema();
  const output = runMysql(`
    SELECT id, account, nickname, password_hash, salt, level, experience,
      next_level_experience, liked_count, following_count, followers_count, status, bio
    FROM users
    WHERE account = ${sqlValue(account)}
    LIMIT 1;
  `);
  if (!output) return null;
  const fields = output.split("\t");
  return {
    id: fields[0],
    account: fields[1],
    nickname: fields[2],
    passwordHash: fields[3],
    salt: fields[4],
    level: Number(fields[5] || 1),
    experience: Number(fields[6] || 0),
    nextLevelExperience: Number(fields[7] || 100),
    likedCount: Number(fields[8] || 0),
    followingCount: Number(fields[9] || 0),
    followersCount: Number(fields[10] || 0),
    status: fields[11] || "正常",
    bio: fields[12] || "浮生社区用户",
  };
}

function selectUserById(id) {
  ensureAuthSchema();
  const output = runMysql(`
    SELECT id, account, nickname, password_hash, salt, level, experience,
      next_level_experience, liked_count, following_count, followers_count, status, bio
    FROM users
    WHERE id = ${sqlValue(id)}
    LIMIT 1;
  `);
  if (!output) return null;
  const fields = output.split("\t");
  return {
    id: fields[0],
    account: fields[1],
    nickname: fields[2],
    passwordHash: fields[3],
    salt: fields[4],
    level: Number(fields[5] || 1),
    experience: Number(fields[6] || 0),
    nextLevelExperience: Number(fields[7] || 100),
    likedCount: Number(fields[8] || 0),
    followingCount: Number(fields[9] || 0),
    followersCount: Number(fields[10] || 0),
    status: fields[11] || "正常",
    bio: fields[12] || "浮生社区用户",
  };
}

function publicUser(user) {
  return {
    id: user.id,
    account: user.account,
    nickname: user.nickname,
    level: user.level,
    experience: user.experience,
    nextLevelExperience: user.nextLevelExperience,
    likedCount: user.likedCount,
    followingCount: user.followingCount,
    followersCount: user.followersCount,
    status: user.status,
    bio: user.bio,
  };
}

function parseMysqlRows(output) {
  if (!output) return [];
  return output.split(/\r?\n/).filter(Boolean).map((line) => line.split("\t"));
}

function parseJsonField(value, fallback) {
  try {
    return JSON.parse(value || "");
  } catch (error) {
    return fallback;
  }
}

function normalizeSavedTeam(fields, index) {
  const members = parseJsonField(fields[5], []);
  const ids = members
    .map((member) => member && member.role && member.role.id)
    .map((id) => String(id || ""))
    .filter(Boolean)
    .slice(0, 5);
  const bonds = {};
  members.forEach((member) => {
    const id = member && member.role && member.role.id ? String(member.role.id) : "";
    if (id) bonds[id] = Number(member.bond || 5);
  });
  let recalculated = null;
  if (ids.length === 5) {
    try {
      recalculated = assistantApi.simulateTeam({ ids, bonds });
    } catch (error) {
      recalculated = null;
    }
  }
  const recalculatedValue = Number(recalculated && recalculated.damageValue ? recalculated.damageValue : 0);
  const reliable = recalculatedValue > 0;
  return {
    id: fields[0],
    rank: index + 1,
    name: fields[1],
    damage: reliable ? recalculated.damage : "待测试",
    damageValue: reliable ? recalculatedValue : 0,
    rounds: reliable ? String(recalculated.rounds || fields[4] || "") : "",
    members: reliable && recalculated.team && Array.isArray(recalculated.team.members)
      ? recalculated.team.members
      : members,
    actionRows: reliable && Array.isArray(recalculated.actionRows) ? recalculated.actionRows : [],
  };
}

function isValidClientPasswordHash(value) {
  return /^[a-f0-9]{64}$/i.test(String(value || ""));
}

async function handleAuthApi(request, response) {
  const url = new URL(request.url, `http://${request.headers.host || "localhost"}`);
  if (request.method !== "POST") {
    sendJson(response, 405, { success: false, error: "method_not_allowed" });
    return;
  }
  try {
    const body = await readJsonBody(request);
    const account = String(body.account || "").trim();
    const nickname = String(body.nickname || "").trim();
    const clientPasswordHash = String(body.passwordHash || "").trim().toLowerCase();

    if (!/^[A-Za-z0-9]{1,24}$/.test(account) || !isValidClientPasswordHash(clientPasswordHash)) {
      sendJson(response, 400, { success: false, error: "账号或密码格式不正确" });
      return;
    }

    if (url.pathname === "/api/auth/login") {
      const user = selectUserByAccount(account);
      if (!user) {
        sendJson(response, 401, { success: false, error: "账号不存在或密码错误" });
        return;
      }
      const expected = Buffer.from(user.passwordHash, "hex");
      const actual = Buffer.from(hashPassword(clientPasswordHash, user.salt), "hex");
      if (expected.length !== actual.length || !crypto.timingSafeEqual(expected, actual)) {
        sendJson(response, 401, { success: false, error: "账号不存在或密码错误" });
        return;
      }
      sendJson(response, 200, {
        success: true,
        message: "登录成功",
        token: crypto.randomBytes(24).toString("hex"),
        data: publicUser(user),
      });
      return;
    }

    if (url.pathname === "/api/auth/register") {
      if (!/^\d{11}$/.test(account)) {
        sendJson(response, 400, { success: false, error: "注册账号必须为 11 位数字" });
        return;
      }
      if (!/^[\u4e00-\u9fa5A-Za-z0-9]{1,16}$/.test(nickname)) {
        sendJson(response, 400, { success: false, error: "昵称只能使用中文、英文或数字" });
        return;
      }
      if (selectUserByAccount(account)) {
        sendJson(response, 409, { success: false, error: "账号已存在" });
        return;
      }
      const id = crypto.randomUUID();
      const salt = crypto.randomBytes(16).toString("hex");
      const storedPasswordHash = hashPassword(clientPasswordHash, salt);
      ensureAuthSchema();
      runMysql(`
        INSERT INTO users (
          id, account, nickname, password_hash, salt, level, experience,
          next_level_experience, liked_count, following_count, followers_count, status, bio
        ) VALUES (
          ${sqlValue(id)}, ${sqlValue(account)}, ${sqlValue(nickname)},
          ${sqlValue(storedPasswordHash)}, ${sqlValue(salt)}, 1, 0, 100, 0, 0, 0,
          ${sqlValue("正常")}, ${sqlValue("探索浮生游戏世界，分享真实攻略心得。")}
        );
      `);
      const user = selectUserByAccount(account);
      sendJson(response, 200, {
        success: true,
        message: "注册成功",
        token: crypto.randomBytes(24).toString("hex"),
        data: publicUser(user),
      });
      return;
    }

    sendJson(response, 404, { success: false, error: "not_found" });
  } catch (error) {
    sendJson(response, 500, {
      success: false,
      error: "auth_api_error",
      message: error.message || String(error),
    });
  }
}

async function handleUserApi(request, response) {
  const url = new URL(request.url, `http://${request.headers.host || "localhost"}`);
  try {
    ensureUserDataSchema();

    if (request.method === "GET") {
      const userId = String(url.searchParams.get("userId") || "").trim();
      if (!userId) {
        sendJson(response, 401, { success: false, error: "user_required" });
        return;
      }
      const user = selectUserById(userId);
      if (!user) {
        sendJson(response, 404, { success: false, error: "user_not_found" });
        return;
      }

      if (url.pathname === "/api/user/profile") {
        sendJson(response, 200, { success: true, data: publicUser(user) });
        return;
      }

      if (url.pathname === "/api/user/posts") {
        const rows = parseMysqlRows(runMysql(`
          SELECT p.id, u.nickname, p.title, p.content, p.topic, p.likes, p.comments, p.is_pinned
          FROM user_posts p
          JOIN users u ON u.id = p.user_id
          WHERE p.user_id = ${sqlValue(userId)}
          ORDER BY p.created_at DESC
          LIMIT 80;
        `));
        sendJson(response, 200, {
          success: true,
          data: rows.map((fields) => ({
            id: fields[0],
            author: fields[1],
            title: fields[2],
            content: fields[3],
            topic: fields[4],
            likes: Number(fields[5] || 0),
            comments: Number(fields[6] || 0),
            isPinned: fields[7] === "1",
          })),
        });
        return;
      }

      if (url.pathname === "/api/user/favorites") {
        const rows = parseMysqlRows(runMysql(`
          SELECT id, title, type, summary
          FROM user_favorites
          WHERE user_id = ${sqlValue(userId)}
          ORDER BY created_at DESC
          LIMIT 120;
        `));
        sendJson(response, 200, {
          success: true,
          data: rows.map((fields) => ({
            id: fields[0],
            title: fields[1],
            type: fields[2],
            summary: fields[3],
          })),
        });
        return;
      }

      if (url.pathname === "/api/user/history") {
        const rows = parseMysqlRows(runMysql(`
          SELECT id, title, type, summary
          FROM user_browsing_history
          WHERE user_id = ${sqlValue(userId)}
          ORDER BY viewed_at DESC
          LIMIT 120;
        `));
        sendJson(response, 200, {
          success: true,
          data: rows.map((fields) => ({
            id: fields[0],
            title: fields[1],
            type: fields[2],
            summary: fields[3],
          })),
        });
        return;
      }

      if (url.pathname === "/api/user/messages") {
        const rows = parseMysqlRows(runMysql(`
          SELECT id, type, title, content, DATE_FORMAT(created_at, '%m/%d %H:%i'), is_unread
          FROM user_messages
          WHERE user_id = ${sqlValue(userId)}
          ORDER BY created_at DESC
          LIMIT 120;
        `));
        sendJson(response, 200, {
          success: true,
          data: rows.map((fields) => ({
            id: fields[0],
            type: fields[1],
            title: fields[2],
            content: fields[3],
            time: fields[4],
            unread: fields[5] === "1",
          })),
        });
        return;
      }

      if (url.pathname === "/api/user/teams") {
        const rows = parseMysqlRows(runMysql(`
          SELECT id, team_name, damage, damage_value, rounds, members_json, action_rows_json
          FROM user_saved_teams
          WHERE user_id = ${sqlValue(userId)}
          ORDER BY created_at DESC
          LIMIT 80;
        `));
        sendJson(response, 200, {
          success: true,
          data: rows.map((fields, index) => normalizeSavedTeam(fields, index)),
        });
        return;
      }

      if (url.pathname === "/api/user/feedback") {
        const rows = parseMysqlRows(runMysql(`
          SELECT id, type, title, status, DATE_FORMAT(created_at, '%m/%d %H:%i')
          FROM user_feedback
          WHERE user_id = ${sqlValue(userId)}
          ORDER BY created_at DESC
          LIMIT 60;
        `));
        sendJson(response, 200, {
          success: true,
          data: rows.map((fields) => ({
            id: fields[0],
            type: fields[1],
            title: fields[2],
            status: fields[3],
            time: fields[4],
          })),
        });
        return;
      }

      sendJson(response, 404, { success: false, error: "not_found" });
      return;
    }

    if (request.method === "DELETE" && url.pathname === "/api/user/teams") {
      const userId = String(url.searchParams.get("userId") || "").trim();
      const id = String(url.searchParams.get("id") || "").trim();
      if (!userId || !selectUserById(userId)) {
        sendJson(response, 401, { success: false, error: "user_required" });
        return;
      }
      if (!id) {
        sendJson(response, 400, { success: false, error: "team_id_required" });
        return;
      }
      runMysql(`
        DELETE FROM user_saved_teams
        WHERE id = ${sqlValue(id)} AND user_id = ${sqlValue(userId)}
        LIMIT 1;
      `);
      sendJson(response, 200, { success: true, data: { id } });
      return;
    }

    if (request.method === "POST" && url.pathname === "/api/user/teams") {
      const body = await readJsonBody(request);
      const userId = String(body.userId || "").trim();
      const ids = Array.isArray(body.ids) ? body.ids.map((item) => String(item)).filter(Boolean).slice(0, 5) : [];
      const bonds = body.bonds && typeof body.bonds === "object" && !Array.isArray(body.bonds) ? body.bonds : {};
      if (!userId || !selectUserById(userId)) {
        sendJson(response, 401, { success: false, error: "user_required" });
        return;
      }
      if (ids.length !== 5) {
        sendJson(response, 400, { success: false, error: "team_requires_five_roles" });
        return;
      }
      const simulation = assistantApi.simulateTeam({ ids, bonds });
      const savedTeam = simulation.team || {};
      const id = crypto.randomUUID();
      const members = Array.isArray(savedTeam.members) ? savedTeam.members : [];
      const actionRows = Array.isArray(simulation.actionRows) ? simulation.actionRows : [];
      const teamName = String(savedTeam.name || "自定义队伍").slice(0, 64);
      runMysql(`
        INSERT INTO user_saved_teams (
          id, user_id, team_name, damage, damage_value, rounds, members_json, action_rows_json
        ) VALUES (
          ${sqlValue(id)}, ${sqlValue(userId)}, ${sqlValue(teamName)},
          ${sqlValue(simulation.damage || savedTeam.damage || "0")},
          ${Number(simulation.damageValue || savedTeam.damageValue || 0)},
          ${sqlValue(String(simulation.rounds || savedTeam.rounds || ""))},
          ${sqlValue(JSON.stringify(members))},
          ${sqlValue(JSON.stringify(actionRows))}
        );
      `);
      sendJson(response, 200, {
        success: true,
        data: {
          id,
          rank: 1,
          name: teamName,
          damage: simulation.damage || savedTeam.damage || "0",
          damageValue: Number(simulation.damageValue || savedTeam.damageValue || 0),
          rounds: String(simulation.rounds || savedTeam.rounds || ""),
          members,
          actionRows,
        },
      });
      return;
    }

    if (request.method === "POST" && url.pathname === "/api/user/feedback") {
      const body = await readJsonBody(request);
      const userId = String(body.userId || "").trim();
      const type = String(body.type || "建议").trim().slice(0, 24);
      const title = String(body.title || "").trim().slice(0, 96);
      const content = String(body.content || "").trim();
      if (!userId || !selectUserById(userId)) {
        sendJson(response, 401, { success: false, error: "user_required" });
        return;
      }
      if (!title || content.length < 5) {
        sendJson(response, 400, { success: false, error: "feedback_invalid" });
        return;
      }
      const id = crypto.randomUUID();
      runMysql(`
        INSERT INTO user_feedback (id, user_id, type, title, content, status)
        VALUES (${sqlValue(id)}, ${sqlValue(userId)}, ${sqlValue(type)}, ${sqlValue(title)}, ${sqlValue(content)}, ${sqlValue("待处理")});
      `);
      sendJson(response, 200, { success: true, data: { id, status: "待处理" } });
      return;
    }

    sendJson(response, 405, { success: false, error: "method_not_allowed" });
  } catch (error) {
    sendJson(response, 500, {
      success: false,
      error: "user_api_error",
      message: error.message || String(error),
    });
  }
}

async function handleCommunityApi(request, response) {
  const url = new URL(request.url, `http://${request.headers.host || "localhost"}`);
  try {
    ensureUserDataSchema();
    if (request.method === "GET" && url.pathname === "/api/community/categories") {
      const rows = parseMysqlRows(runMysql(`
        SELECT name
        FROM post_categories
        ORDER BY sort_order ASC, created_at ASC;
      `));
      sendJson(response, 200, {
        success: true,
        data: rows.map((fields) => fields[0]).filter(Boolean),
      });
      return;
    }
    sendJson(response, 404, { success: false, error: "not_found" });
  } catch (error) {
    sendJson(response, 500, {
      success: false,
      error: "community_api_error",
      message: error.message || String(error),
    });
  }
}

async function handleAdminApi(request, response) {
  const url = new URL(request.url, `http://${request.headers.host || "localhost"}`);
  try {
    ensureUserDataSchema();
    if (url.pathname !== "/api/admin/post-categories") {
      sendJson(response, 404, { success: false, error: "not_found" });
      return;
    }

    if (request.method === "POST") {
      const body = await readJsonBody(request);
      const name = String(body.name || "").trim().slice(0, 32);
      if (!name) {
        sendJson(response, 400, { success: false, error: "category_name_required" });
        return;
      }
      const sortOrder = Number.isFinite(Number(body.sortOrder)) ? Number(body.sortOrder) : 100;
      const id = crypto.randomUUID();
      runMysql(`
        INSERT INTO post_categories (id, name, sort_order)
        VALUES (${sqlValue(id)}, ${sqlValue(name)}, ${sortOrder})
        ON DUPLICATE KEY UPDATE sort_order = VALUES(sort_order);
      `);
      sendJson(response, 200, { success: true, data: { id, name, sortOrder } });
      return;
    }

    if (request.method === "DELETE") {
      const name = String(url.searchParams.get("name") || "").trim();
      if (!name) {
        sendJson(response, 400, { success: false, error: "category_name_required" });
        return;
      }
      runMysql(`DELETE FROM post_categories WHERE name = ${sqlValue(name)} LIMIT 1;`);
      sendJson(response, 200, { success: true, data: { name } });
      return;
    }

    sendJson(response, 405, { success: false, error: "method_not_allowed" });
  } catch (error) {
    sendJson(response, 500, {
      success: false,
      error: "admin_api_error",
      message: error.message || String(error),
    });
  }
}

async function handleAssistantApi(request, response) {
  const url = new URL(request.url, `http://${request.headers.host || "localhost"}`);
  try {
    if (url.pathname === "/api/assistant/health" && request.method === "GET") {
      sendJson(response, 200, { success: true, data: { mode: "local", ...assistantApi.getStats() } });
      return;
    }
    if (url.pathname === "/api/assistant/characters" && request.method === "GET") {
      sendJson(response, 200, {
        success: true,
        data: assistantApi.getCharacters({
          keyword: url.searchParams.get("keyword") || "",
          rarity: url.searchParams.get("rarity") || "全部",
          element: url.searchParams.get("element") || "全部",
          role: url.searchParams.get("role") || "全部",
        }),
      });
      return;
    }
    if (url.pathname === "/api/assistant/teams" && request.method === "GET") {
      sendJson(response, 200, {
        success: true,
        data: assistantApi.getTeams({
          limit: url.searchParams.get("limit") || 20,
          sort: url.searchParams.get("sort") || "damage",
        }),
      });
      return;
    }
    if (url.pathname === "/api/assistant/stats" && request.method === "GET") {
      sendJson(response, 200, { success: true, data: assistantApi.getStats() });
      return;
    }

    if (request.method !== "POST") {
      sendJson(response, 405, { success: false, error: "method_not_allowed" });
      return;
    }

    const body = await readJsonBody(request);
    if (url.pathname === "/api/assistant/search") {
      sendJson(response, 200, { success: true, data: assistantApi.searchTeams(body) });
      return;
    }
    if (url.pathname === "/api/assistant/recommend") {
      sendJson(response, 200, { success: true, data: assistantApi.recommendTeams(body) });
      return;
    }
    if (url.pathname === "/api/assistant/simulate") {
      sendJson(response, 200, { success: true, data: assistantApi.simulateTeam(body) });
      return;
    }
    if (url.pathname === "/api/assistant/lab") {
      sendJson(response, 200, { success: true, data: assistantApi.labSnapshot(body) });
      return;
    }
    sendJson(response, 404, { success: false, error: "not_found" });
  } catch (error) {
    sendJson(response, 500, {
      success: false,
      error: "assistant_api_error",
      message: error.message || String(error),
    });
  }
}

http.createServer((request, response) => {
  if (request.method === "OPTIONS") {
    response.writeHead(204, {
      "Access-Control-Allow-Origin": "*",
      "Access-Control-Allow-Methods": "GET,POST,PUT,DELETE,OPTIONS",
      "Access-Control-Allow-Headers": "Content-Type, Authorization",
    });
    response.end();
    return;
  }
  if (request.url.startsWith("/api/assistant/")) {
    handleAssistantApi(request, response);
    return;
  }
  if (request.url.startsWith("/api/user/")) {
    handleUserApi(request, response);
    return;
  }
  if (request.url.startsWith("/api/community/")) {
    handleCommunityApi(request, response);
    return;
  }
  if (request.url.startsWith("/api/admin/")) {
    handleAdminApi(request, response);
    return;
  }
  if (request.url.startsWith("/api/auth/")) {
    handleAuthApi(request, response);
    return;
  }
  if (
    request.url.startsWith("/local-tenka-search")
    || request.url.startsWith("/local-tenka-search-count")
    || request.url.startsWith("/tenka-api/")
    || request.url.startsWith("/tenka-site/")
  ) {
    sendOfflineEndpoint(response);
    return;
  }
  sendStatic(request, response);
}).listen(port, () => {
  console.log(`浮生社区网站已启动: http://localhost:${port}/`);
});
