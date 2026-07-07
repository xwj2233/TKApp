const fs = require("fs");
const path = require("path");
const vm = require("vm");

const rootDir = __dirname;
const vendorDir = path.join(rootDir, "vendor", "tenkaassist");
const recommendPath = path.join(vendorDir, "data", "recommend-data.json");
const commonPath = path.join(vendorDir, "js", "common.js");
const characterPath = path.join(vendorDir, "js", "characterJson.js");

const rarityLabels = {
  3: "SSR",
  2: "SR",
  1: "R",
  0: "N",
};

const elementLabels = {
  0: "火属性",
  1: "水属性",
  2: "风属性",
  3: "光属性",
  4: "暗属性",
};

const roleLabels = {
  0: "攻击者",
  1: "治疗者",
  2: "守护者",
  3: "辅助者",
  4: "妨碍者",
};

let characterCache = null;
let teamCache = null;
let translationCache = null;

function createVmContext() {
  const noop = () => {};
  const element = {
    addEventListener: noop,
    appendChild: noop,
    classList: { add: noop, remove: noop, toggle: noop },
    dataset: {},
    innerHTML: "",
    parentNode: { removeChild: noop },
    querySelector: () => null,
    querySelectorAll: () => [],
    remove: noop,
    setAttribute: noop,
    style: {},
    textContent: "",
    value: "",
  };
  const document = {
    addEventListener: noop,
    body: element,
    cookie: "",
    createElement: () => ({ ...element }),
    documentElement: element,
    head: element,
    getElementById: () => null,
    querySelector: () => null,
    querySelectorAll: () => [],
  };
  const localStorage = {
    getItem: () => null,
    removeItem: noop,
    setItem: noop,
  };
  const context = {
    console,
    document,
    localStorage,
    navigator: { language: "zh-CN" },
    window: {},
  };
  context.global = context;
  context.globalThis = context;
  context.window = context;
  return vm.createContext(context);
}

function readScriptExports(scriptPath, exportSnippet) {
  const context = createVmContext();
  const script = fs.readFileSync(scriptPath, "utf8");
  vm.runInContext(`${script}\n${exportSnippet}`, context, {
    filename: scriptPath,
    timeout: 3000,
  });
  return context;
}

function getTranslations() {
  if (translationCache) return translationCache;
  try {
    const context = readScriptExports(
      commonPath,
      "globalThis.__translations = typeof translations !== 'undefined' ? translations : (typeof translate !== 'undefined' ? translate : {});"
    );
    translationCache = context.__translations || {};
  } catch (error) {
    translationCache = {};
  }
  return translationCache;
}

function getCharactersMap() {
  if (characterCache) return characterCache;
  const context = readScriptExports(
    characterPath,
    "globalThis.__chJSON = chJSON; globalThis.__liberationList = typeof liberationList !== 'undefined' ? liberationList : [];"
  );
  const raw = context.__chJSON || {};
  characterCache = new Map();
  const rows = Array.isArray(raw.data)
    ? raw.data.map((value) => [String(value.id), value])
    : Object.entries(raw);
  rows.forEach(([id, value]) => {
    if (!id || id === "data") return;
    characterCache.set(String(id), normalizeCharacter(id, value));
  });
  return characterCache;
}

function getRawTeams() {
  if (teamCache) return teamCache;
  const parsed = JSON.parse(fs.readFileSync(recommendPath, "utf8"));
  teamCache = parsed
    .map((raw, index) => normalizeTeam(raw, index + 1))
    .filter((team) => team.members.length === 5);
  return teamCache;
}

function translateText(value) {
  const text = String(value || "");
  if (!text) return text;
  const translations = getTranslations();
  const hit = translations[text];
  if (!hit) return text;
  if (typeof hit === "string") return hit;
  return hit.sc || hit.cn || hit.zh || hit.en || text;
}

function translateTeamName(name) {
  const text = String(name || "队伍");
  const direct = translateText(text);
  if (direct !== text) return direct;
  if (text.endsWith("덱")) {
    const base = text.slice(0, -1);
    const translated = translateText(base);
    return translated && translated !== base ? `${translated}队` : `${base}队`;
  }
  return text;
}

function parseComp(compstr) {
  return String(compstr || "")
    .split(/\s+/)
    .map((item) => Number(item))
    .filter(Boolean)
    .map(String);
}

function normalizeCharacter(id, raw) {
  const safeRaw = raw || {};
  const rawName = safeRaw.name || id;
  return {
    id: String(id),
    name: translateText(rawName),
    rawName,
    rarity: rarityLabels[safeRaw.rarity] || "SSR",
    element: elementLabels[safeRaw.element] || "未知属性",
    role: roleLabels[safeRaw.role] || "未知定位",
    imageUrl: `/images/characters/cs${id}_0_0.webp`,
    hp: Number(safeRaw.hp || 0),
    atk: Number(safeRaw.atk || 0),
    cd: Number(safeRaw.cd || 0),
    hpUp: Number(safeRaw.hpUp || 0),
  };
}

function normalizeTeam(raw, rank) {
  const compIds = parseComp(raw.compstr);
  const characters = getCharactersMap();
  const members = compIds
    .map((id) => characters.get(String(id)))
    .filter(Boolean)
    .map((role) => ({ role, bond: 5 }));
  const damageValue = Number(raw.recommend || raw.vote || raw.score || 0);
  return {
    id: String(raw.id || rank),
    rank,
    name: translateTeamName(raw.name),
    rawName: String(raw.name || ""),
    damageValue,
    damage: formatDamage(damageValue),
    rounds: String(Math.round(Number(raw.ranking || 0)) || parseRoundCount(raw.description) || ""),
    members,
    actionRows: formatActionRows(raw.description),
    description: String(raw.description || ""),
    compIds,
    recommend: Number(raw.recommend || 0),
    vote: Number(raw.vote || 0),
    score: Number(raw.score || 0),
    createdAt: String(raw.create_at || ""),
    updatedAt: String(raw.update_at || ""),
    creator: String(raw.creator || ""),
    updater: String(raw.updater || ""),
  };
}

function parseRoundCount(description) {
  const rows = String(description || "")
    .split(/\r?\n/)
    .map((line) => line.trim())
    .filter(Boolean);
  return rows.length;
}

function formatActionRows(description) {
  return String(description || "")
    .split(/\r?\n/)
    .map((line) => line.trim())
    .filter(Boolean)
    .map((line) =>
      line
        .replace(/턴/g, "回合")
        .replace(/평/g, "攻")
        .replace(/궁/g, "大")
        .replace(/방/g, "防")
        .replace(/\s*:\s*/g, "：")
        .replace(/\s*>\s*/g, " > ")
    );
}

function formatDamage(value) {
  const amount = Number(value || 0);
  if (!Number.isFinite(amount) || amount <= 0) return "0";
  if (amount >= 100000000) return `${(amount / 100000000).toFixed(2)}亿`;
  if (amount >= 10000) return `${(amount / 10000).toFixed(1)}万`;
  return String(Math.round(amount));
}

function getCharacters(options = {}) {
  const keyword = String(options.keyword || "").trim().toLowerCase();
  const rarity = String(options.rarity || "全部");
  const element = String(options.element || "全部");
  const role = String(options.role || "全部");
  let rows = Array.from(getCharactersMap().values());
  if (keyword) {
    rows = rows.filter((item) =>
      item.name.toLowerCase().includes(keyword) ||
      item.rawName.toLowerCase().includes(keyword) ||
      item.id.includes(keyword)
    );
  }
  if (rarity !== "全部") rows = rows.filter((item) => item.rarity === rarity);
  if (element !== "全部") rows = rows.filter((item) => item.element === element);
  if (role !== "全部") rows = rows.filter((item) => item.role === role);
  return rows;
}

function sortTeams(rows, sort = "damage") {
  const sorted = [...rows];
  if (sort === "new") {
    sorted.sort((a, b) => String(b.updatedAt || b.createdAt).localeCompare(String(a.updatedAt || a.createdAt)));
  } else if (sort === "vote") {
    sorted.sort((a, b) => b.vote - a.vote);
  } else {
    sorted.sort((a, b) => b.damageValue - a.damageValue);
  }
  return sorted.map((team, index) => ({ ...team, rank: index + 1 }));
}

function getTeams(options = {}) {
  const limit = clampLimit(options.limit, 20);
  return sortTeams(getRawTeams(), options.sort).slice(0, limit);
}

function asStringSet(value) {
  return new Set((Array.isArray(value) ? value : []).map(String).filter(Boolean));
}

function searchTeams(options = {}) {
  const selected = asStringSet(options.selectedIds);
  const banned = asStringSet(options.bannedIds);
  const leaderId = String(options.leaderId || "");
  const limit = clampLimit(options.limit, 20);
  let rows = getRawTeams().filter((team) => {
    const ids = team.compIds.map(String);
    if ([...selected].some((id) => !ids.includes(id))) return false;
    if ([...banned].some((id) => ids.includes(id))) return false;
    if (leaderId && ids[0] !== leaderId) return false;
    return true;
  });
  rows = sortTeams(rows, options.sort);
  return rows.slice(0, limit);
}

function recommendTeams(options = {}) {
  const owned = asStringSet(options.ownedIds);
  const required = asStringSet(options.requiredIds);
  const excluded = asStringSet(options.excludedIds);
  const limit = clampLimit(options.limit, 20);
  let rows = getRawTeams().filter((team) => {
    const ids = team.compIds.map(String);
    if ([...required].some((id) => !ids.includes(id))) return false;
    if ([...excluded].some((id) => ids.includes(id))) return false;
    if (owned.size >= 5) return ids.every((id) => owned.has(id));
    if (owned.size > 0) return ids.some((id) => owned.has(id));
    return true;
  });
  rows = sortTeams(rows, options.sort);
  return rows.slice(0, limit);
}

function normalizeBonds(ids, bonds) {
  const map = bonds && typeof bonds === "object" && !Array.isArray(bonds) ? bonds : {};
  const array = Array.isArray(bonds) ? bonds : null;
  return ids.map((id, index) => {
    const value = array ? array[index] : map[id];
    const parsed = Number(value || 5);
    return Math.min(5, Math.max(1, Number.isFinite(parsed) ? Math.round(parsed) : 5));
  });
}

function calculateDamage(team, bonds) {
  if (!team) return { value: 0, engine: "empty" };
  const normalized = normalizeBonds(team.compIds, bonds);
  const allFive = normalized.every((item) => item === 5);
  const allOne = normalized.every((item) => item === 1);
  if (allFive && team.recommend > 0) {
    return { value: team.recommend, engine: "precomputed-recommend-local" };
  }
  if (allOne && team.vote > 0) {
    return { value: team.vote, engine: "precomputed-vote-local" };
  }
  if (team.recommend > 0 && team.vote > 0) {
    const averageBond = normalized.reduce((sum, value) => sum + value, 0) / normalized.length;
    const ratio = (averageBond - 1) / 4;
    return {
      value: Math.round(team.vote + (team.recommend - team.vote) * ratio),
      engine: "bond-interpolation-local",
    };
  }
  const fallback = team.recommend || team.vote || team.score || 0;
  if (fallback > 0) {
    return { value: Math.round(fallback), engine: "precomputed-fallback-local" };
  }
  return { value: 0, engine: "manual-required-local" };
}

function estimateDamage(ids, bonds) {
  const characters = getCharactersMap();
  const base = ids.reduce((sum, id, index) => {
    const role = characters.get(String(id));
    const atk = role ? role.atk : 3000;
    return sum + atk * 55000 * (1 + ((bonds[index] || 1) - 1) * 0.18);
  }, 0);
  return Math.round(base * Math.max(1, ids.length / 3));
}

function simulateTeam(options = {}) {
  const ids = Array.isArray(options.ids) ? options.ids.map(String).filter(Boolean).slice(0, 5) : [];
  const teamId = String(options.teamId || "");
  const matched = teamId
    ? getRawTeams().find((team) => team.id === teamId)
    : findTeamByIds(ids);
  const team = matched || createAdhocTeam(ids);
  const damage = calculateDamage(team, options.bonds);
  const displayDamage = damage.value > 0 ? formatDamage(damage.value) : "待测试";
  const displayRounds = damage.value > 0 ? (team.rounds || String(team.actionRows.length || 1)) : "";
  const displayActionRows = damage.value > 0 ? team.actionRows : [];
  return {
    team: {
      ...team,
      damageValue: damage.value,
      damage: displayDamage,
      rounds: displayRounds,
      actionRows: displayActionRows,
      members: team.members.map((member, index) => ({
        role: member.role,
        bond: normalizeBonds(team.compIds, options.bonds)[index] || member.bond,
      })),
    },
    bossHp: 10854389981,
    bossHpText: "108.54亿",
    damageValue: damage.value,
    damage: displayDamage,
    currentTurn: 1,
    rounds: displayRounds,
    actionRows: displayActionRows,
    engine: damage.engine,
  };
}

function findTeamByIds(ids) {
  if (!ids.length) return null;
  const key = ids.map(String).join(" ");
  return getRawTeams().find((team) => team.compIds.join(" ") === key) || null;
}

function createAdhocTeam(ids) {
  const characters = getCharactersMap();
  const compIds = ids.slice(0, 5);
  const members = compIds
    .map((id) => characters.get(String(id)))
    .filter(Boolean)
    .map((role) => ({ role, bond: 5 }));
  return {
    id: "custom",
    rank: 0,
    name: "自定义队伍",
    rawName: "custom",
    damageValue: 0,
    damage: "待测试",
    rounds: "",
    members,
    actionRows: [],
    description: "",
    compIds,
    recommend: 0,
    vote: 0,
    score: 0,
    createdAt: "",
    updatedAt: "",
    creator: "local",
    updater: "local",
  };
}

function labSnapshot(options = {}) {
  const simulation = simulateTeam(options);
  return {
    team: simulation.team,
    actionRows: simulation.actionRows,
    damage: simulation.damage,
    damageValue: simulation.damageValue,
    bossHpText: simulation.bossHpText,
    engine: simulation.engine,
    params: simulation.team.members.map((member, index) => ({
      slot: index + 1,
      id: member.role.id,
      name: member.role.name,
      bond: member.bond,
      hp: member.role.hp,
      atk: member.role.atk,
      cd: member.role.cd,
    })),
  };
}

function getStats() {
  const teams = getRawTeams();
  const countByCharacter = new Map();
  teams.forEach((team) => {
    team.compIds.forEach((id) => countByCharacter.set(id, (countByCharacter.get(id) || 0) + 1));
  });
  const topCharacters = [...countByCharacter.entries()]
    .sort((a, b) => b[1] - a[1])
    .slice(0, 20)
    .map(([id, count]) => ({ role: getCharactersMap().get(String(id)), count }));
  return {
    characterCount: getCharactersMap().size,
    teamCount: teams.length,
    topCharacters,
  };
}

function clampLimit(value, fallback) {
  const number = Number(value || fallback);
  if (!Number.isFinite(number)) return fallback;
  return Math.min(100, Math.max(1, Math.round(number)));
}

module.exports = {
  getCharacters,
  getStats,
  getTeams,
  labSnapshot,
  recommendTeams,
  searchTeams,
  simulateTeam,
};
