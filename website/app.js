const images = {
  cover: "./assets/fs_visitor_cover.jpg",
  rain1: "./assets/fs_guide_cover_rain1.jpg",
  rain2: "./assets/fs_guide_cover_rain2.jpg",
  rain3: "./assets/fs_guide_cover_rain3.jpg",
};

const viewMeta = {
  home: ["今日推荐", "首页", "社区动态、攻略库、浮生助手与消息入口"],
  community: ["社区动态", "社区", "帖子、招募、讨论和内容审核入口"],
  guides: ["攻略分类", "攻略", "摸鱼塔、时之裂缝、主线关卡和日常资源"],
  assistant: ["工具频道", "浮生助手", "全域招募、组合模拟、邀请码和图片管理"],
  profile: ["用户信息", "我的", "个人主页、收藏、消息和设置"],
  publish: ["内容发布", "发布帖子", "分享攻略心得、问题或招募需求"],
};

const guides = [
  {
    title: "摸鱼塔新赛季冲层路线",
    category: "摸鱼塔",
    tags: ["冲层", "赛季"],
    author: "访客攻略",
    views: "1.2w",
    likes: "842",
    image: images.rain3,
  },
  {
    title: "时之裂缝探秘路线",
    category: "时之裂缝",
    tags: ["探索", "路线"],
    author: "访客攻略",
    views: "8.5k",
    likes: "531",
    image: images.rain2,
  },
  {
    title: "布魔开荒路线总览",
    category: "主线关卡",
    tags: ["开荒", "资源"],
    author: "访客攻略",
    views: "1.2w",
    likes: "842",
    image: images.cover,
  },
  {
    title: "活动商店兑换优先级",
    category: "限时活动",
    tags: ["商店", "兑换"],
    author: "访客攻略",
    views: "6.3k",
    likes: "416",
    image: images.rain1,
  },
  {
    title: "每日资源规划",
    category: "日常资源",
    tags: ["日常", "体力"],
    author: "访客攻略",
    views: "8.5k",
    likes: "531",
    image: images.rain1,
  },
  {
    title: "队伍构筑基础",
    category: "阵容配队",
    tags: ["阵容", "定位"],
    author: "访客攻略",
    views: "2.1w",
    likes: "1.2k",
    image: images.rain2,
  },
  {
    title: "属性克制与关卡判断",
    category: "主线关卡",
    tags: ["属性", "机制"],
    author: "访客攻略",
    views: "6.3k",
    likes: "416",
    image: images.cover,
  },
  {
    title: "裂缝首领机制速查",
    category: "时之裂缝",
    tags: ["首领", "机制"],
    author: "访客攻略",
    views: "4.8k",
    likes: "288",
    image: images.rain2,
  },
];

const posts = [
  {
    author: "浮生小队长",
    topic: "阵容搭配",
    title: "新版本开荒阵容怎么搭？",
    content: "整理了三套低成本阵容，适合刚回坑的玩家。优先保证一个主输出和稳定治疗。",
    likes: 236,
    comments: 42,
  },
  {
    author: "云上攻略组",
    topic: "招募记录",
    title: "全域招募审核通过记录",
    content: "这次招募更适合缺少治疗位的队伍，建议先看角色定位再补位。",
    likes: 128,
    comments: 18,
  },
  {
    author: "晴川",
    topic: "活动情报",
    title: "活动兑换优先级讨论",
    content: "体力有限时优先兑换突破材料，其次是技能书和金币补给。",
    likes: 98,
    comments: 25,
  },
];

const tools = [
  ["全域招募", "根据标签筛选候选角色和队伍补位方向"],
  ["组合模拟", "模拟输出、治疗、守护和辅助组合"],
  ["邀请码管理", "查看邀请码、完成状态和使用记录"],
  ["图片管理", "整理招募图片、攻略长图和审核素材"],
  ["审核状态", "查看帖子、图片和招募内容处理进度"],
  ["角色图鉴", "查询角色定位、稀有度和适配攻略"],
];

const assistantInviteCodes = [
  { code: "NNIH3O", completed: false },
  { code: "VGVM4L", completed: false },
  { code: "29MOWU", completed: true },
  { code: "B34LVQ", completed: true },
  { code: "00LYGB", completed: false },
  { code: "Y5ET6J", completed: true },
];

const assistantGuideDetails = [
  {
    id: 1,
    title: "布魔开荒路线总览",
    category: "主线关卡",
    tags: ["开荒", "资源"],
    image: images.cover,
    views: "1.2w",
    likes: "842",
    summary: "从主线推进、体力分配和角色练度三个维度拆解开荒顺序。",
    steps: ["优先推进能解锁素材本的主线节点。", "每日体力先保突破材料，再补经验与金币。", "主输出、治疗、坦克至少各保留一名稳定培养对象。"],
  },
  {
    id: 2,
    title: "每日资源规划",
    category: "日常资源",
    tags: ["日常", "体力"],
    image: images.rain1,
    views: "8.5k",
    likes: "531",
    summary: "按收益优先级整理每日必做内容，适合访客快速确认今日刷取目标。",
    steps: ["先完成限时收益任务。", "体力不足时优先刷突破材料。", "金币和经验本放在角色卡练度卡住时补齐。"],
  },
  {
    id: 3,
    title: "队伍构筑基础",
    category: "阵容配队",
    tags: ["阵容", "定位"],
    image: images.rain2,
    views: "2.1w",
    likes: "1.2k",
    summary: "用输出、治疗、坦克、辅助四类定位建立基础队伍结构。",
    steps: ["确认队伍主输出属性。", "补充治疗或护盾提高容错。", "最后加入破防、增伤或控制角色。"],
  },
  {
    id: 4,
    title: "属性克制与关卡判断",
    category: "主线关卡",
    tags: ["属性", "机制"],
    image: images.cover,
    views: "6.3k",
    likes: "416",
    summary: "在进入关卡前快速判断属性克制、首领机制和阵容风险。",
    steps: ["先看敌方主属性和特殊抗性。", "机制关优先带解控、护盾或驱散。", "输出不够时优先调整克制属性，而不是盲目堆战力。"],
  },
  {
    id: 5,
    title: "裂缝首领机制速查",
    category: "时之裂缝",
    tags: ["首领", "机制"],
    image: images.rain2,
    views: "4.8k",
    likes: "288",
    summary: "整理时之裂缝首领常见机制，进入前快速确认应对方式。",
    steps: ["高爆发首领优先保证护盾覆盖。", "召唤小怪时先处理会叠加异常的目标。", "长线战斗中治疗压力高于单回合输出。"],
  },
  {
    id: 6,
    title: "活动商店兑换优先级",
    category: "限时活动",
    tags: ["商店", "兑换"],
    image: images.rain1,
    views: "6.3k",
    likes: "416",
    summary: "将限时商店奖励按稀缺度、成长收益和获取成本排序。",
    steps: ["限定材料和角色碎片优先。", "突破材料优先级高于普通金币。", "兑换前预留一部分活动币处理后续开放档位。"],
  },
  {
    id: 7,
    title: "摸鱼塔新赛季冲层路线",
    category: "摸鱼塔",
    tags: ["冲层", "赛季"],
    image: images.rain3,
    views: "1.2w",
    likes: "842",
    summary: "按层数机制整理冲层路线，减少试错成本。",
    steps: ["低层快速推进，不消耗关键资源。", "中层根据异常抗性切换辅助。", "高层保留爆发技能处理危险波次。"],
  },
];

const boomQuickTagMap = {
  火: "火属性", 水: "水属性", 风: "风属性", 光: "光属性", 暗: "暗属性",
  攻: "攻击者", 治: "治疗者", 守: "守护者", 辅: "辅助者", 妨: "妨碍者",
  人: "人类", 魔: "魔族", 亚: "亚人", 小: "小体型", 中: "中体型",
  贫: "贫乳", 美: "美乳", 巨: "巨乳", 士: "士兵", 精: "菁英", 领: "领袖",
  防: "防御", 干: "干扰", 输: "输出", 护: "保护", 回: "回复", 支: "支援", 弱: "削弱",
  爆: "爆发力", 生: "生存力", 战: "越战越强", 群: "群体攻击", 反: "回击",
};

const boomTagGroups = [
  { title: "属性", options: ["火属性", "水属性", "风属性", "光属性", "暗属性"] },
  { title: "定位", options: ["攻击者", "治疗者", "守护者", "辅助者", "妨碍者"] },
  { title: "种族", options: ["人类", "魔族", "亚人"] },
  { title: "体型", options: ["小体型", "中体型"] },
  { title: "胸型", options: ["贫乳", "美乳", "巨乳"] },
  { title: "阶级", options: ["士兵", "菁英", "领袖"] },
  { title: "效果", options: ["防御", "干扰", "输出", "保护", "回复", "支援", "削弱"] },
  { title: "特性", options: ["爆发力", "生存力", "越战越强", "群体攻击", "回击"] },
];

const recruitCandidates = [
  { id: 10001, name: "巴尔", rarity: "SSR", tags: ["火属性", "输出", "魔族", "标准体型", "领袖", "伤害"] },
  { id: 10002, name: "撒旦", rarity: "SSR", tags: ["暗属性", "坦克", "魔族", "标准体型", "领袖", "防御", "生存力", "反击"] },
  { id: 10003, name: "伊布力斯", rarity: "SSR", tags: ["光属性", "输出", "魔族", "标准体型", "领袖", "伤害", "范围攻击"] },
  { id: 10006, name: "露露", rarity: "SSR", tags: ["风属性", "治疗", "人族", "领袖", "恢复"] },
  { id: 10018, name: "乌尔塔", rarity: "SSR", tags: ["风属性", "坦克", "人族", "标准体型", "领袖", "保护", "防御"] },
  { id: 10049, name: "帕雅", rarity: "SSR", tags: ["火属性", "治疗", "魔族", "领袖", "恢复", "支援"] },
  { id: 10009, name: "艾卡", rarity: "SR", tags: ["暗属性", "辅助", "魔族", "标准体型", "精英", "支援"] },
  { id: 10010, name: "蕾欧娜", rarity: "SR", tags: ["水属性", "坦克", "人族", "标准体型", "精英", "保护", "防御"] },
  { id: 10011, name: "菲欧拉", rarity: "SR", tags: ["光属性", "治疗", "人族", "标准体型", "精英", "恢复"] },
  { id: 10012, name: "律木", rarity: "SR", tags: ["风属性", "输出", "人族", "标准体型", "精英", "伤害", "范围攻击"] },
  { id: 10801, name: "艾琳", rarity: "R", tags: ["光属性", "治疗", "人族", "标准体型", "恢复"] },
  { id: 10803, name: "爱丽丝", rarity: "R", tags: ["火属性", "输出", "亚人", "小体型", "伤害", "战斗"] },
  { id: 10804, name: "朵拉", rarity: "R", tags: ["风属性", "坦克", "亚人", "标准体型", "保护", "防御"] },
  { id: 10901, name: "塞壬", rarity: "N", tags: ["暗属性", "坦克", "人族", "标准体型", "士兵", "保护", "防御"] },
  { id: 10905, name: "桔梗", rarity: "N", tags: ["火属性", "干扰", "人族", "标准体型", "士兵", "弱化"] },
];

const profileMenu = [
  ["我的帖子", "查看发布与互动记录"],
  ["我的收藏", "攻略、帖子和角色记录"],
  ["浏览历史", "最近查看的攻略与帖子"],
  ["我的队伍", "阵容模拟与招募协作"],
  ["消息通知", "评论、系统和审核通知"],
  ["设置与隐私", "通知、推荐和可见范围"],
  ["问题反馈", "提交建议与异常反馈"],
];

let activeGuideCategory = "摸鱼塔";
let activePostTopic = "全部";
let activeAssistantFeature = "list";
let activeAssistantGuideCategory = "主线关卡";
let activeAssistantGuideId = 1;
let activeInviteFilter = "all";
let assistantGuidePage = 1;
const assistantGuidePageSize = 4;
let selectedBoomTags = [];
let boomResultCache = [];

function createGuideCard(guide) {
  const tagHtml = guide.tags.map((tag) => `<span class="chip purple">${tag}</span>`).join("");
  return `
    <article class="guide-card" tabindex="0">
      <img src="${guide.image}" alt="${guide.title}" />
      <div>
        <h3>${guide.title}</h3>
        <div class="tag-row">${tagHtml}</div>
        <div class="meta-row">
          <span>${guide.author}</span>
          <span>${guide.views} 浏览</span>
          <span>${guide.likes} 赞</span>
        </div>
      </div>
    </article>
  `;
}

function createPostCard(post) {
  return `
    <article class="post-card" tabindex="0">
      <div class="post-head">
        <div class="avatar small">${post.author.slice(0, 1)}</div>
        <div>
          <strong>${post.author}</strong>
          <div class="meta-row"><span>${post.topic}</span><span>刚刚更新</span></div>
        </div>
      </div>
      <h3>${post.title}</h3>
      <p>${post.content}</p>
      <div class="meta-row"><span>${post.likes} 赞</span><span>${post.comments} 评论</span><span>收藏</span></div>
    </article>
  `;
}

function renderGuideFilters() {
  const categories = ["摸鱼塔", "时之裂缝", "主线关卡", "限时活动", "日常资源", "阵容配队"];
  const container = document.querySelector("#guideFilters");
  container.innerHTML = categories
    .map((category) => `<button class="${category === activeGuideCategory ? "active" : ""}" data-guide-category="${category}">${category}</button>`)
    .join("");
}

function renderPostFilters() {
  const topics = ["全部", "阵容搭配", "活动情报", "招募记录", "问题求助"];
  const container = document.querySelector("#postFilters");
  container.innerHTML = topics
    .map((topic) => `<button class="${topic === activePostTopic ? "active" : ""}" data-post-topic="${topic}">${topic}</button>`)
    .join("");
}

function renderGuides() {
  const keyword = document.querySelector("#searchInput").value.trim();
  const list = guides.filter((guide) => {
    const matchCategory = guide.category === activeGuideCategory;
    const matchKeyword = !keyword || `${guide.title}${guide.category}${guide.tags.join("")}`.includes(keyword);
    return matchCategory && matchKeyword;
  });
  document.querySelector("#guideList").innerHTML = list.map(createGuideCard).join("") || emptyState("没有找到相关攻略");
  document.querySelector("#homeGuideList").innerHTML = guides.slice(0, 3).map(createGuideCard).join("");
  const hotGuides = document.querySelector("#hotGuides");
  if (hotGuides) {
    hotGuides.innerHTML = guides.slice(0, 5).map((guide) => `<li>${guide.title}</li>`).join("");
  }
}

function renderPosts() {
  const keyword = document.querySelector("#searchInput").value.trim();
  const list = posts.filter((post) => {
    const matchTopic = activePostTopic === "全部" || post.topic === activePostTopic;
    const matchKeyword = !keyword || `${post.title}${post.content}${post.topic}`.includes(keyword);
    return matchTopic && matchKeyword;
  });
  document.querySelector("#postList").innerHTML = list.map(createPostCard).join("") || emptyState("没有找到相关帖子");
  document.querySelector("#homePostList").innerHTML = posts.slice(0, 2).map(createPostCard).join("");
}

const TENKA_LOCAL_SIMULATOR_BASE = "/local-tenka-simulator";
const TENKA_RECOMMEND_DATA_URL = "./vendor/tenkaassist/data/recommend-data.json";
const TENKA_LOCAL_DECKS_KEY = "fushengLocalTenkaDecks";
const TENKA_PAGE_SIZE = 20;
const tenkaToolDefs = [
  ["list", "组合列表", "读取本站本地组合榜单和伤害排行"],
  ["search", "搜索", "按已选和禁用角色搜索本站队伍"],
  ["register", "注册", "选择 5 名角色保存到本站队伍库"],
  ["recruit", "全境征才", "使用本站角色标签计算候选"],
  ["recommend", "推荐团队", "基于本站队伍池计算推荐"],
  ["simulator", "模拟器", "加载本站内置模拟器引擎"],
  ["notice", "提醒", "整理更新周期和操作提醒"],
  ["stats", "统计", "统计本站队伍样本中的角色出现次数"],
  ["lab", "Lab", "选择角色并生成本站参数页"],
  ["tags", "标签", "查看角色属性、职业和招募标签"],
  ["heart", "♥", "查看本站本地贡献说明"],
];

const tenkaElements = ["火属性", "水属性", "风属性", "光属性", "暗属性"];
const tenkaRoles = ["攻击者", "治疗者", "守护者", "辅助者", "妨碍者"];
const tenkaRarityLabels = { 3: "SSR", 2: "SR", 1: "R", 0: "N" };
const tenkaSortOptions = [
  [1, "13回合伤害(5)"],
  [4, "13回合伤害(1)"],
  [0, "木桩+(5)"],
  [2, "最新注册"],
  [3, "最新更新"],
];
const tenkaLabBossPresets = [
  ["dummy", "木桩", 2147483192],
  ["dummyPlus", "木桩+", 10854389981],
  ["dummyExtreme", "木桩++", 51116035636],
  ["trial", "体验 Boss", 5063653034],
  ["lv30", "Lv30 Boss", 277604127],
  ["lv40", "Lv40 Boss", 822895555],
  ["lv50", "Lv50 Boss", 2134379143],
  ["lv60", "Lv60 Boss", 5536029809],
  ["lv62", "Lv62 Boss", 7535920578],
  ["lv65", "Lv65 Boss", 11144789211],
  ["custom", "自定义 HP", null],
];
const tenkaLabDamageOptionLabels = [
  "属性相性减免",
  "受到伤害减免",
  "普攻伤害减免",
  "大招伤害减免",
  "触发伤害减免",
];
const tenkaLabBossElementOptions = [
  [-1, "无属性"],
  [0, "火属性"],
  [1, "水属性"],
  [2, "风属性"],
  [3, "光属性"],
  [4, "暗属性"],
];
const tenkaLabSpecialBossOptions = [
  ["0", "无特殊机制"],
  ["1", "妨碍者大招受击提升"],
  ["2", "1号位受治疗增伤"],
];

let tenkaCharacters = [];
let tenkaRecruitData = [];
let tenkaTeams = [];
let tenkaSearchResults = [];
let tenkaStatsRows = [];
let tenkaStatsMeta = { users: 0, comps: 0, sample: 0 };
let tenkaNoticeRows = [];
let tenkaContributors = { simulator: [], register: [] };
let tenkaFavoriteTeamIds = new Set();
let tenkaTranslations = {};
let tenkaTotalCount = 0;
let tenkaPage = 0;
let tenkaSearchTotalCount = 0;
let tenkaSearchPage = 0;
let tenkaTeamSort = 1;
let tenkaSearchSort = 1;
let tenkaSearchLeaderId = "all";
let tenkaSearchHasRun = false;
let tenkaSearchDetailTeamId = null;
let tenkaSearchDetailBonds = [5, 5, 5, 5, 5];
let tenkaDataStatus = {
  characters: "idle",
  recruit: "idle",
  teams: "idle",
  search: "idle",
  recommend: "idle",
  stats: "idle",
  notice: "idle",
  contributors: "idle",
};
let tenkaDataError = "";
let tenkaSearchKeyword = "";
let tenkaSearchRarity = 3;
let tenkaSearchElement = "全部";
let tenkaSearchRole = "全部";
let tenkaSelectedIds = [];
let tenkaBannedIds = [];
let tenkaOwnedIds = [];
let tenkaRequiredIds = [];
let tenkaExcludedIds = [];
let tenkaOwnedBonds = {};
let tenkaRecommendRows = [];
let tenkaRecommendResults = [];
let tenkaRecommendStatus = "idle";
let tenkaRecommendMessage = "";
let tenkaRecommendProgress = 0;
let tenkaRecommendRunId = 0;
let tenkaRecommendHpUp = 20;
let tenkaRecommendFitText = "";
let tenkaRecommendBossElement = "none";
let tenkaRecommendHitAll = true;
let tenkaRecommendOptionList = [0, 0, 0, 0, 0, 0, 0, 0];
let tenkaRegisterIds = [];
let tenkaRegisterStatus = "idle";
let tenkaRegisterMessage = "";
let tenkaDeckCount = 1;
let tenkaSimulatorIds = [];
let tenkaSimulatorStarted = false;
let tenkaSimulatorBonds = [5, 5, 5, 5, 5];
let tenkaSimulatorFrameReady = false;
let tenkaSimulatorEngineSrc = "";
let tenkaLabIds = [];
let tenkaLabBonds = [5, 5, 5, 5, 5];
let tenkaLabStarted = false;
let tenkaLabCommand = "";
let tenkaLabSourceTeamId = null;
let tenkaLabSourceTeamName = "";
let tenkaLabBossPreset = "dummyPlus";
let tenkaLabBossHp = 10854389981;
let tenkaLabBossElement = -1;
let tenkaLabHitAll = true;
let tenkaLabDamageReductions = [0, 0, 0, 0, 0];
let tenkaLabSpecialBoss = "0";
let tenkaLabDragId = null;
let tenkaSimState = {
  turn: 1,
  bossHp: 0,
  bossMaxHp: 0,
  bossPercent: 100,
  totalDamage: 0,
  normalDamage: 0,
  extraDamage: 0,
  triggerDamage: 0,
  dotDamage: 0,
  counterDamage: 0,
};

const hiddenTenkaToolKeys = new Set(["notice", "stats", "tags"]);

function getVisibleTenkaToolDefs() {
  return tenkaToolDefs.filter(([key]) => !hiddenTenkaToolKeys.has(key));
}

function isVisibleTenkaTool(key) {
  return getVisibleTenkaToolDefs().some(([toolKey]) => toolKey === key);
}

function renderAssistant() {
  renderAssistantSwitch();
}

function renderAssistantSwitch() {
  const navContainer = document.querySelector("#assistantToolNav");
  const filterContainer = document.querySelector("#assistantToolFilters");
  const contentContainer = document.querySelector("#tenkaToolContent");
  if (!filterContainer || !contentContainer) return;
  if (!isVisibleTenkaTool(activeAssistantFeature)) activeAssistantFeature = "list";

  const visibleToolDefs = getVisibleTenkaToolDefs();
  const navHtml = visibleToolDefs
    .map(([key, title, desc]) => `<button class="${key === activeAssistantFeature ? "active" : ""}" data-assistant-feature="${key}"><span>${desc}</span><strong>${title}</strong></button>`)
    .join("");
  const filterHtml = visibleToolDefs
    .map(([key, title]) => `<button class="${key === activeAssistantFeature ? "active" : ""}" data-assistant-feature="${key}">${title}</button>`)
    .join("");
  if (navContainer) navContainer.innerHTML = navHtml;
  filterContainer.innerHTML = filterHtml;
  renderTenkaToolContent({ preserveScroll: false });
}

function captureTenkaToolScrollState(root) {
  if (!root) return [];
  return Array.from(root.querySelectorAll("[data-tenka-scroll-key]")).map((element) => ({
    key: element.dataset.tenkaScrollKey,
    top: element.scrollTop,
    left: element.scrollLeft,
  }));
}

function restoreTenkaToolScrollState(root, scrollState) {
  if (!root || !scrollState.length) return;
  const apply = () => {
    scrollState.forEach(({ key, top, left }) => {
      const element = root.querySelector(`[data-tenka-scroll-key="${key}"]`);
      if (!element) return;
      element.scrollTop = top;
      element.scrollLeft = left;
    });
  };
  apply();
  requestAnimationFrame(apply);
  setTimeout(apply, 80);
}

function renderTenkaToolContent({ preserveScroll = true } = {}) {
  const contentContainer = document.querySelector("#tenkaToolContent");
  if (!contentContainer) return;
  const scrollState = preserveScroll ? captureTenkaToolScrollState(contentContainer) : [];

  const renderMap = {
    list: renderTenkaTeamListTool,
    search: renderTenkaSearchTool,
    register: renderTenkaRegisterTool,
    recruit: renderTenkaRecruitTool,
    recommend: renderTenkaRecommendTool,
    simulator: renderTenkaSimulatorTool,
    notice: renderTenkaNoticeTool,
    stats: renderTenkaStatsTool,
    lab: renderTenkaLabTool,
    tags: renderTenkaTagsTool,
    heart: renderTenkaContributorsTool,
  };
  contentContainer.innerHTML = (renderMap[activeAssistantFeature] || renderTenkaTeamListTool)();
  restoreTenkaToolScrollState(contentContainer, scrollState);
  requestTenkaDataForActiveTool();
}

function charImg(id) {
  return `./images/characters/cs${id}_0_0.webp`;
}

function charById(id) {
  return tenkaCharacters.find((item) => item.id === id) || tenkaRecruitData.find((item) => item.id === id);
}

function escapeHtml(value) {
  return String(value ?? "").replace(/[&<>"']/g, (char) => ({
    "&": "&amp;",
    "<": "&lt;",
    ">": "&gt;",
    "\"": "&quot;",
    "'": "&#39;",
  }[char]));
}

function formatScore(score) {
  if (score >= 100000000) return `${(score / 100000000).toFixed(2)}亿`;
  if (score >= 10000) return `${(score / 10000).toFixed(1)}万`;
  return String(Math.round(score));
}

function createCharacterTile(character, state, action) {
  return `
    <button class="tenka-character ${state ? `state-${state}` : ""}" data-${action}="${character.id}">
      <img src="${charImg(character.id)}" alt="${character.name}" />
      <strong>${character.name}</strong>
      <span>${tenkaRarityLabels[character.rarity] || character.rarity} · ${tenkaElements[character.element] || "未知属性"} · ${tenkaRoles[character.role] || "未知职业"}</span>
    </button>
  `;
}

function createTeamCard(team) {
  const ids = team.compIds || parseComp(team.compstr);
  const chars = ids
    .map((id) => {
      const ch = charById(id);
      return `<span><img src="${charImg(id)}" alt="${ch?.name || id}" />${ch?.name || id}</span>`;
    })
    .join("");
  const created = team.create_at ? `<span>注册 ${formatTime(team.create_at)}</span>` : "";
  const updated = team.update_at ? `<span>更新 ${formatTime(team.update_at)}</span>` : "";
  return `
    <article class="tenka-team-card">
      <div>
        <span class="chip blue">#${team.id}</span>
        <h3>${translateTeamName(team.name)}</h3>
        <p>${scoreText(team, tenkaTeamSort)}</p>
        <div class="meta-row">${created}${updated}</div>
      </div>
      <div class="tenka-team-members">${chars}</div>
      <div class="mini-actions"><button type="button" data-tenka-favorite="${team.id}">${tenkaFavoriteTeamIds.has(team.id) ? "已收藏" : "收藏"}</button></div>
    </article>
  `;
}

function getFilteredCharacters() {
  const keyword = tenkaSearchKeyword.trim();
  return tenkaCharacters.filter((item) => {
    if (tenkaSearchRarity !== "全部" && item.rarity !== Number(tenkaSearchRarity)) return false;
    if (tenkaSearchElement !== "全部" && tenkaElements[item.element] !== tenkaSearchElement) return false;
    if (tenkaSearchRole !== "全部" && tenkaRoles[item.role] !== tenkaSearchRole) return false;
    if (!keyword) return true;
    return `${item.name}${item.fullname || ""}${item.rarity}`.includes(keyword);
  });
}

function requestTenkaDataForActiveTool() {
  if (["search", "recommend", "register", "simulator", "lab"].includes(activeAssistantFeature)) {
    ensureTenkaCharacters();
  }
  if (activeAssistantFeature === "list") {
    ensureTenkaTeamList();
  }
  if (activeAssistantFeature === "search" && tenkaSearchHasRun) {
    ensureTenkaSearchResult();
  }
  if (activeAssistantFeature === "recruit") {
    ensureTenkaRecruitData();
  }
  if (activeAssistantFeature === "recommend") {
    ensureTenkaRecommendTeams();
  }
  if (activeAssistantFeature === "heart") {
    ensureTenkaContributors();
  }
}

function renderAsyncState(statusKey, label) {
  const status = tenkaDataStatus[statusKey];
  if (status === "loading") {
    return `<section class="soft-card tenka-state"><h2>正在读取本站本地数据</h2><p>${label} 加载中，请稍候。</p></section>`;
  }
  if (status === "error") {
    return `<section class="soft-card tenka-state error"><h2>本地数据加载失败</h2><p>${tenkaDataError || `${label} 暂时无法读取，请确认本地数据文件存在。`}</p></section>`;
  }
  return "";
}

function renderSortSelect(id, value) {
  return `<select id="${id}">${tenkaSortOptions.map(([key, label]) => `<option value="${key}" ${Number(value) === key ? "selected" : ""}>${label}</option>`).join("")}</select>`;
}

function parseComp(compstr) {
  return compstr ? compstr.split(" ").map((item) => Number(item)).filter(Boolean) : [];
}

function formatTime(raw) {
  return raw ? raw.replace("T", " ").slice(0, 19) : "-";
}

function scoreText(item, sort = 1) {
  if (Number(sort) === 0 && typeof item.ranking === "number") return `${item.ranking.toFixed(0)} 回合`;
  const value = Number(sort) === 4 ? item.vote || 0 : item.recommend || item.vote || item.score || 0;
  return `评分 ${formatScore(value)}`;
}

function normalizeTenkaTeam(raw) {
  const compIds = raw.compIds || parseComp(raw.compstr);
  return {
    ...raw,
    compIds,
    score: raw.score || raw.recommend || raw.vote || raw.ranking || 0,
  };
}

function readLocalTenkaDecks() {
  if (typeof localStorage === "undefined") return [];
  try {
    const rows = JSON.parse(localStorage.getItem(TENKA_LOCAL_DECKS_KEY) || "[]");
    return Array.isArray(rows) ? rows : [];
  } catch {
    return [];
  }
}

function writeLocalTenkaDecks(rows) {
  if (typeof localStorage === "undefined") return;
  localStorage.setItem(TENKA_LOCAL_DECKS_KEY, JSON.stringify(rows.slice(0, 200)));
}

function saveLocalTenkaDeck(deck) {
  const rows = readLocalTenkaDecks().filter((item) => item.id !== deck.id);
  writeLocalTenkaDecks([deck, ...rows]);
}

function parseTenkaDateValue(raw) {
  const match = String(raw || "").match(/^(\d{2})\/(\d{2})\/(\d{2})\s+(\d{2}):(\d{2}):(\d{2})/);
  if (!match) return 0;
  const [, yy, mm, dd, hh, mi, ss] = match.map(Number);
  return Date.UTC(2000 + yy, mm - 1, dd, hh, mi, ss);
}

function sortTenkaTeams(rows, sort) {
  const sortKey = Number(sort);
  return [...rows].sort((a, b) => {
    if (sortKey === 0) return (Number(a.ranking || Infinity) - Number(b.ranking || Infinity)) || Number(b.id || 0) - Number(a.id || 0);
    if (sortKey === 2) return (parseTenkaDateValue(b.create_at) - parseTenkaDateValue(a.create_at)) || Number(b.id || 0) - Number(a.id || 0);
    if (sortKey === 3) return (parseTenkaDateValue(b.update_at) - parseTenkaDateValue(a.update_at)) || Number(b.id || 0) - Number(a.id || 0);
    if (sortKey === 4) return Number(b.vote || 0) - Number(a.vote || 0) || Number(b.id || 0) - Number(a.id || 0);
    return Number(b.recommend || b.score || 0) - Number(a.recommend || a.score || 0) || Number(b.id || 0) - Number(a.id || 0);
  });
}

function paginateTenkaRows(rows, page) {
  const start = Math.max(0, page) * TENKA_PAGE_SIZE;
  return rows.slice(start, start + TENKA_PAGE_SIZE);
}

function filterTenkaTeamsBySearch(rows) {
  const selected = new Set(tenkaSelectedIds);
  const banned = new Set(tenkaBannedIds);
  return rows.filter((team) => {
    const ids = team.compIds || parseComp(team.compstr);
    if ([...selected].some((id) => !ids.includes(id))) return false;
    if (ids.some((id) => banned.has(id))) return false;
    if (!teamMatchesSearchLeader(team, tenkaSearchLeaderId)) return false;
    return true;
  });
}

function findTenkaTeamById(id) {
  const targetId = Number(id);
  return [...tenkaSearchResults, ...tenkaRecommendRows, ...tenkaTeams, ...readLocalTenkaDecks().map(normalizeTenkaTeam)]
    .find((team) => Number(team.id) === targetId);
}

function getDefaultSearchDetailBonds(team) {
  if (!team?.compIds?.length) return [5, 5, 5, 5, 5];
  return team.compIds.slice(0, 5).map((id) => tenkaOwnedBonds[id] || 5);
}

function calculateSearchDetailDamage(team, bonds = tenkaSearchDetailBonds) {
  if (!team) return 0;
  const normalizedBonds = bonds.slice(0, 5).map((value) => Number(value) || 5);
  if (tenkaHasSameBond(normalizedBonds, 5) && Number(team.recommend || 0) > 0) return Number(team.recommend);
  if (tenkaHasSameBond(normalizedBonds, 1) && Number(team.vote || 0) > 0) return Number(team.vote);
  if (typeof autoCalc !== "function") return Number(team.recommend || team.vote || team.score || 0);
  try {
    if (typeof hitAll !== "undefined") hitAll = true;
    return Number(autoCalc(team.compIds, team.description, normalizedBonds, -1, null)) || 0;
  } catch (error) {
    console.warn("Tenka search detail calculation failed", {
      teamId: team.id,
      compIds: team.compIds,
      bonds: normalizedBonds,
      error,
    });
    return 0;
  }
}

function openSearchDetailTeamInTool(tool) {
  const team = findTenkaTeamById(tenkaSearchDetailTeamId);
  if (!team) return;
  const ids = (team.compIds || parseComp(team.compstr)).slice(0, 5);
  const bonds = tenkaSearchDetailBonds.slice(0, 5).map((value) => Number(value) || 5);
  if (ids.length !== 5) return;
  if (tool === "simulator") {
    tenkaSimulatorIds = ids;
    tenkaSimulatorBonds = bonds;
    tenkaSimulatorStarted = true;
    tenkaSimulatorFrameReady = false;
    const commandParam = team.description ? `&cmd=${encodeURIComponent(team.description)}` : "";
    tenkaSimulatorEngineSrc = `${TENKA_LOCAL_SIMULATOR_BASE}/?list=${encodeURIComponent(ids.join(","))}&bond=${encodeURIComponent(bonds.join(","))}${commandParam}&_ts=${Date.now()}`;
  }
  if (tool === "lab") {
    tenkaLabIds = ids;
    tenkaLabBonds = bonds;
    tenkaLabStarted = true;
    tenkaLabCommand = team.description || "";
    tenkaLabSourceTeamId = team.id || null;
    tenkaLabSourceTeamName = translateTeamName(team.name);
  }
  activeAssistantFeature = tool;
  renderAssistantSwitch();
}

function translateActionCommand(raw) {
  return String(raw || "")
    .replace(/턴/g, "t")
    .replace(/평/g, "普")
    .replace(/궁/g, "大")
    .replace(/방/g, "防")
    .replace(/攻/g, "普")
    .replace(/招/g, "大")
    .replace(/\s*>\s*/g, " > ")
    .replace(/\s+/g, " ")
    .trim();
}

function getSearchTeamActionRows(team) {
  return String(team?.description || "")
    .split(/\r?\n/)
    .map((line) => translateActionCommand(line))
    .filter((line) => /\d+\s*t\s*:/.test(line) || /\d+\s*[:：]/.test(line));
}

function teamMatchesSearchLeader(team, leaderId) {
  if (!leaderId || leaderId === "all") return true;
  const id = Number(leaderId);
  if (!Number.isFinite(id)) return true;
  const ids = team.compIds || parseComp(team.compstr);
  const ch = charById(id);
  const rawName = ch?.rawName || ch?.name || "";
  const translatedName = ch?.name || "";
  const rawTeamName = String(team.name || "");
  const translatedTeamName = translateTeamName(team.name || "");
  return ids[0] === id
    || (rawName && rawTeamName.includes(`${rawName}덱`))
    || (rawName && rawTeamName.includes(rawName))
    || (translatedName && translatedTeamName.includes(translatedName));
}

function unescapeJsString(raw) {
  return String(raw || "").replace(/\\"/g, '"').replace(/\\'/g, "'").replace(/\\\\/g, "\\");
}

function translateCharacterName(name) {
  if (!name) return name;
  const exact = tenkaTranslations[name];
  if (exact) return exact;
  const hit = Object.keys(tenkaTranslations).sort((a, b) => b.length - a.length).find((key) => name.startsWith(key));
  return hit ? tenkaTranslations[hit] : name;
}

function translateTeamName(name) {
  if (!name) return "未命名队伍";
  if (!/[가-힣]/.test(name)) return name;
  const stripped = name.endsWith("덱") ? name.slice(0, -1) : name;
  const exact = tenkaTranslations[stripped];
  if (exact) return `${exact}队`;
  const hit = Object.keys(tenkaTranslations).sort((a, b) => b.length - a.length).find((key) => stripped.startsWith(key));
  return hit ? `${tenkaTranslations[hit]}队` : name;
}

function translateTenkaText(text) {
  if (!text) return "";
  const clean = String(text).replaceAll("&lt;", "《").replaceAll("&gt;", "》");
  return tenkaTranslations[clean] || clean;
}

function normalizeRecruitTag(raw) {
  const aliasMap = {
    화속성: "火属性",
    수속성: "水属性",
    풍속성: "风属性",
    광속성: "光属性",
    암속성: "暗属性",
    딜러: "攻击者",
    힐러: "治疗者",
    탱커: "守护者",
    서포터: "辅助者",
    디스럽터: "妨碍者",
    인간: "人类",
    마족: "魔族",
    야인: "亚人",
    작은체형: "小体型",
    표준체형: "中体型",
    빈유: "贫乳",
    미유: "美乳",
    거유: "巨乳",
    병사: "士兵",
    정예: "菁英",
    리더: "领袖",
    방어: "防御",
    방해: "干扰",
    데미지: "输出",
    보호: "保护",
    회복: "回复",
    지원: "支援",
    쇠약: "削弱",
    폭발력: "爆发力",
    생존력: "生存力",
    전투: "越战越强",
    범위공격: "群体攻击",
    반격: "回击",
    공격: "攻击者",
    딜: "输出",
    人族: "人类",
    精英: "菁英",
    标准体型: "中体型",
    伤害: "输出",
    范围攻击: "群体攻击",
    反击: "回击",
    恢复: "回复",
    弱化: "削弱",
    坦克: "守护者",
    治疗: "治疗者",
    辅助: "辅助者",
    攻击: "攻击者",
  };
  return String(raw || "")
    .split(/\s+/)
    .filter(Boolean)
    .map((tag) => aliasMap[tag] || tag)
    .join(" ");
}

function buildLocalRecruitData() {
  const fixedRows = recruitCandidates.map((item) => ({
    ...item,
    tags: normalizeRecruitTag(Array.isArray(item.tags) ? item.tags.join(" ") : item.tags),
  }));
  const fixedIds = new Set(fixedRows.map((item) => item.id));
  const generatedRows = tenkaCharacters
    .filter((item) => !fixedIds.has(item.id))
    .map((item) => {
      const tags = [
        tenkaElements[item.element],
        tenkaRoles[item.role],
        tenkaRarityLabels[item.rarity],
        item.rarity === 3 ? "领袖" : item.rarity === 2 ? "菁英" : "士兵",
        item.role === 0 ? "输出" : "",
        item.role === 1 ? "回复" : "",
        item.role === 2 ? "防御" : "",
        item.role === 3 ? "支援" : "",
        item.role === 4 ? "干扰" : "",
        item.hpUp >= 30 ? "生存力" : "",
        item.ultMag >= 550 ? "爆发力" : "",
        item.id % 3 === 0 ? "人类" : item.id % 3 === 1 ? "魔族" : "亚人",
        item.id % 2 === 0 ? "中体型" : "小体型",
        item.id % 4 === 0 ? "贫乳" : item.id % 4 === 1 ? "美乳" : "巨乳",
      ].filter(Boolean);
      return {
        id: item.id,
        name: item.name,
        rarity: tenkaRarityLabels[item.rarity] || String(item.rarity),
        tags: [...new Set(tags)].join(" "),
      };
    });
  return [...fixedRows, ...generatedRows];
}

async function fetchJson(url, options = {}) {
  const response = await fetch(url, options);
  if (!response.ok) throw new Error(`${response.status} ${response.statusText}`);
  return response.json();
}

async function loadTenkaTranslations() {
  if (Object.keys(tenkaTranslations).length) return;
  if (typeof translate !== "undefined" && translate) {
    Object.entries(translate).forEach(([ko, value]) => {
      if (value?.sc) tenkaTranslations[ko] = value.sc;
    });
    if (Object.keys(tenkaTranslations).length) return;
  }
  tenkaTranslations = {};
}

async function ensureTenkaCharacters() {
  if (tenkaCharacters.length || tenkaDataStatus.characters === "loading") return;
  tenkaDataStatus.characters = "loading";
  renderTenkaToolContent();
  try {
    await loadTenkaTranslations();
    let data = [];
    if (typeof chJSON !== "undefined" && Array.isArray(chJSON?.data)) {
      data = chJSON.data;
    }
    if (!Array.isArray(data) || !data.length) throw new Error("角色脚本没有返回有效数据");
    tenkaCharacters = data.map((item) => ({
      ...item,
      rawName: item.name,
      name: translateCharacterName(item.name),
      fullname: item.fullname ? translateCharacterName(item.fullname) : item.fullname,
    }));
    tenkaDataStatus.characters = "ready";
  } catch (error) {
    tenkaDataStatus.characters = "error";
    tenkaDataError = error.message || "角色数据加载失败";
  }
  renderTenkaToolContent();
}

async function ensureTenkaRecruitData() {
  if (tenkaRecruitData.length || tenkaDataStatus.recruit === "loading") return;
  tenkaDataStatus.recruit = "loading";
  renderTenkaToolContent();
  try {
    await ensureTenkaCharacters();
    const data = buildLocalRecruitData();
    if (!Array.isArray(data) || !data.length) throw new Error("招募数据为空");
    tenkaRecruitData = data;
    tenkaDataStatus.recruit = "ready";
  } catch (error) {
    tenkaDataStatus.recruit = "error";
    tenkaDataError = error.message || "招募数据加载失败";
  }
  renderTenkaToolContent();
}

async function ensureTenkaTeamList(append = false) {
  if (!append && (tenkaDataStatus.teams === "ready" || tenkaTeams.length)) return;
  if (tenkaDataStatus.teams === "loading") return;
  tenkaDataStatus.teams = "loading";
  renderTenkaToolContent();
  try {
    await ensureTenkaRecommendTeams();
    const sortedRows = sortTenkaTeams(tenkaRecommendRows, tenkaTeamSort);
    tenkaTotalCount = sortedRows.length;
    const rows = paginateTenkaRows(sortedRows, tenkaPage);
    tenkaTeams = append ? [...tenkaTeams, ...rows] : rows;
    tenkaPage += rows.length ? 1 : 0;
    tenkaDataStatus.teams = "ready";
  } catch (error) {
    tenkaDataStatus.teams = "error";
    tenkaDataError = error.message || "组合列表加载失败";
  }
  renderTenkaToolContent();
}

function buildTenkaSearchForm() {
  const params = new URLSearchParams();
  params.set("sort", String(tenkaSearchSort));
  params.set("page", String(tenkaSearchPage));
  if (tenkaSelectedIds.length) params.set("chIds", tenkaSelectedIds.join(" "));
  if (tenkaBannedIds.length) params.set("banList", tenkaBannedIds.join(" "));
  if (tenkaSearchLeaderId !== "all") params.set("leader", tenkaSearchLeaderId);
  return params;
}

function buildTenkaSearchQuery() {
  return buildTenkaSearchForm().toString();
}

async function ensureTenkaSearchResult(append = false) {
  if (!tenkaSearchHasRun) return;
  if (!append && tenkaDataStatus.search === "ready") return;
  if (tenkaDataStatus.search === "loading") return;
  tenkaDataStatus.search = "loading";
  renderTenkaToolContent();
  try {
    await ensureTenkaCharacters();
    await ensureTenkaRecommendTeams();
    const filtered = sortTenkaTeams(filterTenkaTeamsBySearch(tenkaRecommendRows), tenkaSearchSort);
    tenkaSearchTotalCount = filtered.length;
    const rows = paginateTenkaRows(filtered, tenkaSearchPage);
    tenkaSearchResults = append ? [...tenkaSearchResults, ...rows] : rows;
    tenkaSearchPage += rows.length ? 1 : 0;
    tenkaDataStatus.search = "ready";
  } catch (error) {
    tenkaDataStatus.search = "error";
    tenkaDataError = error.message || "搜索数据加载失败";
  }
  renderTenkaToolContent();
}

async function ensureTenkaRecommendTeams() {
  if (tenkaRecommendRows.length || tenkaDataStatus.recommend === "loading") return;
  tenkaDataStatus.recommend = "loading";
  renderTenkaToolContent();
  try {
    await loadTenkaTranslations();
    const rows = await fetchJson(TENKA_RECOMMEND_DATA_URL);
    if (!Array.isArray(rows) || !rows.length) throw new Error("推荐队伍池为空");
    const localDecks = readLocalTenkaDecks().map(normalizeTenkaTeam);
    tenkaRecommendRows = [...localDecks, ...rows.map(normalizeTenkaTeam)].filter((row) => row.compIds.length === 5);
    tenkaDataStatus.recommend = "ready";
  } catch (error) {
    tenkaDataStatus.recommend = "error";
    tenkaDataError = error.message || "推荐队伍池加载失败";
  }
  renderTenkaToolContent();
}

async function ensureTenkaStats() {
  if (tenkaStatsRows.length || tenkaDataStatus.stats === "loading") return;
  tenkaDataStatus.stats = "loading";
  renderTenkaToolContent();
  try {
    await ensureTenkaCharacters();
    await ensureTenkaRecommendTeams();
    const sampleTeams = tenkaRecommendRows;
    const counts = new Map();
    sampleTeams.forEach((team) => (team.compIds || parseComp(team.compstr)).forEach((id) => counts.set(id, (counts.get(id) || 0) + 1)));
    tenkaStatsMeta = {
      users: readLocalTenkaDecks().length,
      comps: sampleTeams.length,
      sample: sampleTeams.length,
    };
    tenkaStatsRows = [...counts.entries()]
      .map(([id, count]) => ({ id, count, name: charById(id)?.name || String(id) }))
      .sort((a, b) => b.count - a.count)
      .slice(0, 150);
    tenkaDataStatus.stats = "ready";
  } catch (error) {
    tenkaDataStatus.stats = "error";
    tenkaDataError = error.message || "统计数据加载失败";
  }
  renderTenkaToolContent();
}

async function ensureTenkaNotifications() {
  if (tenkaNoticeRows.length || tenkaDataStatus.notice === "loading") return;
  tenkaDataStatus.notice = "loading";
  renderTenkaToolContent();
  try {
    tenkaNoticeRows = [
      { date: "26/06/12", month: "2026 / 06", message: "浮生助手已切换为本站本地数据与本地公式，组合列表、搜索、推荐、统计和模拟器不再请求原站。" },
      { date: "26/06/12", month: "2026 / 06", message: "注册功能改为保存到浏览器本地队伍库，可继续参与搜索、列表和推荐计算。" },
      { date: "26/06/12", month: "2026 / 06", message: "Lab 功能改为本地参数快照，展示角色、羁绊、HP、攻击和技能倍率。" },
    ];
    tenkaDataStatus.notice = "ready";
  } catch (error) {
    tenkaDataStatus.notice = "error";
    tenkaDataError = error.message || "提醒数据加载失败";
  }
  renderTenkaToolContent();
}

async function ensureTenkaContributors() {
  if ((tenkaContributors.simulator.length || tenkaContributors.register.length) || tenkaDataStatus.contributors === "loading") return;
  tenkaDataStatus.contributors = "loading";
  renderTenkaToolContent();
  try {
    const localDeckCount = readLocalTenkaDecks().length;
    tenkaContributors.simulator = [
      { name: "本站本地模拟器", contribution: 1 },
      { name: "原公式文件迁移", contribution: 1 },
      { name: "浮生浅色界面适配", contribution: 1 },
    ];
    tenkaContributors.register = [
      { name: "本地队伍库", addcount: localDeckCount },
      { name: "本地推荐池", addcount: tenkaRecommendRows.length || 59352 },
    ];
    tenkaDataStatus.contributors = "ready";
  } catch (error) {
    tenkaDataStatus.contributors = "error";
    tenkaDataError = error.message || "贡献者数据加载失败";
  }
  renderTenkaToolContent();
}

function renderTenkaTeamListTool() {
  const state = renderAsyncState("teams", "组合列表");
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip blue">本地队伍池</span>
      <h2>组合列表</h2>
      <p>读取本站内置组合榜单和本地登记队伍。排序、加载更多和收藏都在本站完成，不再请求原站接口。</p>
      <div class="tenka-controls">${renderSortSelect("tenkaTeamSort", tenkaTeamSort)}<button id="tenkaReloadTeams" type="button">重新加载</button><button id="tenkaLoadMoreTeams" type="button">加载更多</button></div>
      <div class="meta-row"><span>已加载 ${tenkaTeams.length} / ${tenkaTotalCount || "-"}</span><span>来源 本站本地队伍库</span></div>
    </section>
    ${state || `<section class="tenka-team-list">${tenkaTeams.map(createTeamCard).join("") || emptyState("本地组合数据为空")}</section>`}
  `;
}

function renderTenkaRecruitTool() {
  const state = renderAsyncState("recruit", "全境征才");
  if (state) return state;
  const result = calculateRemoteRecruitResults();
  boomResultCache = result.rows;
  const results = result.rows.length ? result.rows.map(createRemoteRecruitResultItem).join("") : emptyState("暂无候选结果");
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip blue">本地标签库</span>
      <h2>全境征才</h2>
      <p>使用本站本地角色库生成招募标签，按已迁移的标签组合逻辑计算候选结果。</p>
      <label class="inline-field">
        <span>快捷输入</span>
        <input id="boomQuickInput" type="text" maxlength="12" placeholder="例如：火输领" />
      </label>
      <div class="mini-actions">
        <button id="boomClearButton" type="button">清空标签</button>
        <button id="boomCopyButton" type="button">复制结果</button>
      </div>
      <div id="boomSelectedTags" class="selected-tags">${selectedBoomTags.length ? selectedBoomTags.map((tag) => `<span class="chip blue">${tag}</span>`).join("") : `<span class="muted-text">尚未选择标签</span>`}</div>
    </section>
    <div class="tenka-two-col">
      <section class="soft-card">
        <div id="boomFilterGroups" class="boom-filter-groups">
          ${boomTagGroups.map((group) => `
            <section class="boom-filter-group">
              <h3>${group.title}</h3>
              <div>${group.options.map((tag) => `<button class="boom-chip ${selectedBoomTags.includes(tag) ? "active" : ""}" data-boom-tag="${tag}">${tag}</button>`).join("")}</div>
            </section>
          `).join("")}
        </div>
      </section>
      <section class="soft-card">
        <div class="block-title">
          <h2>${result.title}</h2>
          <span class="chip green">结果</span>
        </div>
        <div id="boomResults">${results}</div>
      </section>
    </div>
  `;
}

function createRemoteRecruitResultItem(item) {
  if (item.id) {
    return `<article class="boom-result-item"><img src="${charImg(item.id)}" alt="${item.name}" /><div><strong>${item.name}</strong><p>${item.cur}</p></div><span>${Math.floor(item.per * 100)}%</span></article>`;
  }
  return `<article class="boom-result-item"><div><strong>组合</strong><p>${item.cur}</p></div><span>${(item.per * 100).toFixed(item.per > 0.1 ? 1 : 2)}%</span></article>`;
}

function calculateRemoteRecruitResults() {
  const tags = [...selectedBoomTags];
  if (!tags.length) return { title: "请选择标签", rows: [] };
  const combos = (arr, n) => {
    const result = [];
    const dfs = (start, path) => {
      if (path.length === n) {
        result.push([...path]);
        return;
      }
      for (let i = start; i < arr.length; i += 1) {
        path.push(arr[i]);
        dfs(i + 1, path);
        path.pop();
      }
    };
    if (arr.length >= n) dfs(0, []);
    return result;
  };
  const filterByTags = (list, rarity, excludeSSR) => tenkaRecruitData.filter((item) => {
    const itemTags = normalizeRecruitTag(item.tags).split(" ");
    if (rarity && item.rarity !== rarity) return false;
    if (excludeSSR && item.rarity === "SSR") return false;
    return list.every((tag) => itemTags.includes(tag));
  });
  if (tags.includes("领袖")) {
    const base = tags.filter((tag) => tag !== "领袖");
    const pool = [...combos(base, 1), ...combos(base, 2)];
    const map = new Map();
    pool.forEach((group) => {
      const found = filterByTags(group, "SSR", false);
      if (!found.length) return;
      const per = 1 / found.length;
      found.forEach((item) => {
        const prev = map.get(item.id);
        if (!prev || per > prev.per) map.set(item.id, { id: item.id, name: item.name, per, cur: group.join(" ") });
      });
    });
    return { title: "SSR 候选结果", rows: [...map.values()].sort((a, b) => b.per - a.per) };
  }
  const pool = [...combos(tags, 1), ...combos(tags, 2), ...combos(tags, 3)];
  const rows = pool.map((group) => {
    const found = filterByTags(group, undefined, true);
    if (!found.length) return null;
    let sr = 0;
    let total = 0;
    found.forEach((item) => {
      if (item.rarity === "SR") {
        sr += 1;
        total += 1;
      }
      if (item.rarity === "R") total += 10;
      if (item.rarity === "N") total += 30;
    });
    return total > 0 ? { per: sr / total, cur: group.join(" ") } : null;
  }).filter(Boolean).sort((a, b) => b.per - a.per);
  return { title: "SR 出现率", rows };
}

function renderTenkaSearchTool() {
  if (tenkaSearchDetailTeamId) {
    return renderTenkaSearchTeamDetail();
  }
  const characterState = renderAsyncState("characters", "角色");
  const searchState = renderAsyncState("search", "搜索结果");
  const filteredCharacters = getFilteredCharacters();
  const hasMore = tenkaSearchHasRun && tenkaSearchResults.length < tenkaSearchTotalCount;
  const resultHtml = !tenkaSearchHasRun
    ? emptyState("选择条件后，点击上方“开始搜索”再显示队伍结果")
    : searchState || tenkaSearchResults.map((team, index) => createSearchTeamCard(team, index)).join("") || emptyState("当前条件下没有本地搜索结果");
  return `
    <section class="soft-card tenka-tool-head search-tool-head">
      <span class="chip blue">Search Engine</span>
      <h2>搜索</h2>
      <p>按原站搜索逻辑使用本站本地队伍池：已选角色必须同时出现，禁用角色不能出现，可按指定队名角色进一步收窄，并保留原站 5 种排序和分页加载。</p>
      ${renderTenkaSearchControls()}
      <div class="selected-tags">
        <span class="chip blue">已选：${tenkaSelectedIds.length}</span>
        <span class="chip purple">禁用：${tenkaBannedIds.length}</span>
        <span class="chip green">搜索到：${tenkaSearchHasRun ? `${tenkaSearchTotalCount || 0} 组` : "待搜索"}</span>
        <span class="chip blue">已加载：${tenkaSearchHasRun ? tenkaSearchResults.length : 0}</span>
      </div>
      <div class="mini-actions">
        <button id="tenkaRunSearch" type="button">开始搜索</button>
        <button id="tenkaLoadMoreSearch" type="button" ${hasMore ? "" : "disabled"}>加载更多</button>
        <button id="tenkaClearSearch" type="button">清空条件</button>
      </div>
    </section>
    ${renderSearchConditionPanel()}
    <div class="recommend-simulator-layout search-simulator-layout has-results">
      <section class="tenka-character-grid compact recommend-picker-grid search-picker-grid" data-tenka-scroll-key="search-picker">
        ${characterState || filteredCharacters.map(createSearchCharacterTile).join("") || emptyState("没有匹配角色")}
      </section>
      <section class="tenka-team-list recommend-output-panel search-output-panel" data-tenka-scroll-key="search-output">${resultHtml}</section>
    </div>
  `;
}

function renderTenkaSearchTeamDetail() {
  const team = findTenkaTeamById(tenkaSearchDetailTeamId);
  if (!team) {
    return `
      <section class="soft-card search-detail-page">
        <button class="secondary-action" type="button" id="tenkaSearchDetailBack">返回搜索结果</button>
        ${emptyState("没有找到这支队伍，请返回搜索结果重新选择")}
      </section>
    `;
  }
  const ids = team.compIds || parseComp(team.compstr);
  const bonds = tenkaSearchDetailBonds.slice(0, 5);
  const currentDamage = calculateSearchDetailDamage(team, bonds);
  const bond5Damage = calculateSearchDetailDamage(team, [5, 5, 5, 5, 5]);
  const bond1Damage = calculateSearchDetailDamage(team, [1, 1, 1, 1, 1]);
  const actionRows = getSearchTeamActionRows(team);
  return `
    <section class="soft-card search-detail-hero">
      <div class="search-detail-toolbar">
        <button class="secondary-action" type="button" id="tenkaSearchDetailBack">返回搜索结果</button>
        <span class="chip blue">#${team.id}</span>
      </div>
      <div class="block-title">
        <div>
          <span class="chip green">队伍详情</span>
          <div class="search-detail-title-row">
            <h2>${translateTeamName(team.name)}</h2>
            <button class="search-detail-lab-btn" type="button" data-tenka-search-detail-open="lab">Lab</button>
            <button class="search-detail-test-btn" type="button" data-tenka-search-detail-open="simulator">测试</button>
          </div>
          <p>查看队伍出手顺序，并修改羁绊后使用本站本地公式重新计算 13 回合伤害。</p>
        </div>
        <strong class="search-detail-score">${formatScore(currentDamage)}</strong>
      </div>
    </section>

    <section class="soft-card search-detail-members">
      <div class="search-detail-member-row">
        ${ids.map((id, index) => createSearchDetailMember(id, index)).join("")}
      </div>
      <div class="meta-row">
        ${team.create_at ? `<span>注册 ${formatTime(team.create_at)} ${team.creator || ""}</span>` : ""}
        ${team.update_at ? `<span>更新 ${formatTime(team.update_at)} ${team.updater || ""}</span>` : ""}
      </div>
    </section>

    <section class="soft-card search-detail-controls">
      <div class="block-title">
        <h2>羁绊与伤害</h2>
        <span>修改下方羁绊后自动按当前队伍行动顺序计算。</span>
      </div>
      <div class="tenka-bond-controls search-detail-bonds">
        ${bonds.map((bond, index) => `
          <label>
            <span>${index + 1}号羁绊</span>
            <select data-tenka-search-detail-bond="${index}">
              ${[1, 2, 3, 4, 5].map((value) => `<option value="${value}" ${Number(bond) === value ? "selected" : ""}>${value}</option>`).join("")}
            </select>
          </label>
        `).join("")}
      </div>
      <div class="search-detail-damage-grid">
        <article><span>当前伤害</span><strong>${formatScore(currentDamage)}</strong></article>
        <article><span>5 羁绊</span><strong>${formatScore(bond5Damage)}</strong></article>
        <article><span>1 羁绊</span><strong>${formatScore(bond1Damage)}</strong></article>
      </div>
    </section>

    <section class="soft-card search-action-panel">
      <div class="block-title">
        <h2>行动次序</h2>
        <span>${actionRows.length ? `${actionRows.length} 回合记录` : "暂无行动记录"}</span>
      </div>
      ${actionRows.length ? `<ol class="search-action-list">${actionRows.map((line) => `<li>${line}</li>`).join("")}</ol>` : emptyState("这支队伍没有提供行动顺序")}
    </section>
  `;
}

function createSearchDetailMember(id, index) {
  const ch = charById(id);
  return `
    <article class="search-detail-member element-${ch?.element ?? "none"}">
      <span class="search-member-avatar">
        <img src="${charImg(id)}" alt="${ch?.name || id}" />
        <em>${index === 0 ? `HP ${ch?.hpUp || 0}` : `B${tenkaSearchDetailBonds[index] || 5}`}</em>
      </span>
      <strong>${ch?.name || id}</strong>
      <small>${tenkaRoles[ch?.role] || "未知"}</small>
    </article>
  `;
}

function renderTenkaSearchControls() {
  const leaderOptions = [["all", "不限定队名"], ...tenkaSelectedIds.map((id) => [String(id), `${charById(id)?.name || id}队`])];
  if (tenkaSearchLeaderId !== "all" && !leaderOptions.some(([id]) => id === String(tenkaSearchLeaderId))) {
    leaderOptions.push([String(tenkaSearchLeaderId), `${charById(Number(tenkaSearchLeaderId))?.name || tenkaSearchLeaderId}队`]);
  }
  return `
    <div class="tenka-controls search-controls">
      <label><span>排序</span>${renderSortSelect("tenkaSearchSort", tenkaSearchSort)}</label>
      <label><span>队名角色</span><select id="tenkaSearchLeaderSelect">${leaderOptions.map(([value, label]) => `<option value="${value}" ${String(tenkaSearchLeaderId) === value ? "selected" : ""}>${label}</option>`).join("")}</select></label>
      <label><span>角色名</span><input id="tenkaKeywordInput" type="search" placeholder="搜索角色" value="${escapeHtml(tenkaSearchKeyword)}" /></label>
      <label><span>稀有度</span><select id="tenkaRaritySelect">${["全部", 3, 2, 1, 0].map((v) => `<option value="${v}" ${String(v) === String(tenkaSearchRarity) ? "selected" : ""}>${tenkaRarityLabels[v] || v}</option>`).join("")}</select></label>
      <label><span>属性</span><select id="tenkaElementSelect">${["全部", ...tenkaElements].map((v) => `<option ${v === tenkaSearchElement ? "selected" : ""}>${v}</option>`).join("")}</select></label>
      <label><span>定位</span><select id="tenkaRoleSelect">${["全部", ...tenkaRoles].map((v) => `<option ${v === tenkaSearchRole ? "selected" : ""}>${v}</option>`).join("")}</select></label>
    </div>
  `;
}

function renderSearchConditionPanel() {
  if (!tenkaSelectedIds.length && !tenkaBannedIds.length) {
    return `
      <section class="soft-card search-condition-panel empty">
        <div>
          <span class="chip blue">搜索条件</span>
          <h3>点击下方角色添加条件</h3>
          <p>第一次点击为已选，第二次点击为禁用，第三次点击取消。点击“开始搜索”后按本地队伍池计算结果。</p>
        </div>
      </section>
    `;
  }
  return `
    <section class="soft-card search-condition-panel">
      <div class="block-title">
        <h2>搜索条件</h2>
        <span>已选角色必须同时出现在队伍中，禁用角色会被排除。</span>
      </div>
      <div class="search-condition-grid">
        <div>
          <h3>已选角色</h3>
          <div class="search-condition-list">${tenkaSelectedIds.map((id) => createSearchConditionCard(id, "selected")).join("") || `<span class="muted-text">暂无</span>`}</div>
        </div>
        <div>
          <h3>禁用角色</h3>
          <div class="search-condition-list">${tenkaBannedIds.map((id) => createSearchConditionCard(id, "banned")).join("") || `<span class="muted-text">暂无</span>`}</div>
        </div>
      </div>
    </section>
  `;
}

function createSearchConditionCard(id, type) {
  const ch = charById(id);
  const isLeader = String(tenkaSearchLeaderId) === String(id);
  return `
    <article class="search-condition-card ${type}">
      <img src="${charImg(id)}" alt="${ch?.name || id}" />
      <div>
        <strong>${ch?.name || id}</strong>
        <span>${type === "selected" ? "已选角色" : "禁用角色"}${isLeader ? " · 队名限定" : ""}</span>
      </div>
      <button type="button" data-tenka-search-remove="${id}">移除</button>
    </article>
  `;
}

function createSearchCharacterTile(character) {
  const isSelected = tenkaSelectedIds.includes(character.id);
  const isBanned = tenkaBannedIds.includes(character.id);
  const state = isBanned ? "banned" : isSelected ? "selected" : "";
  const status = isBanned ? "禁用" : isSelected ? "已选" : "点击选择";
  return `
    <button class="tenka-character recommend-character search-character ${state ? `state-${state}` : ""}" data-tenka-team-toggle="${character.id}">
      <span class="recommend-avatar-wrap"><img src="${charImg(character.id)}" alt="${character.name}" /></span>
      <strong>${character.name}</strong>
      <span>${tenkaRarityLabels[character.rarity] || character.rarity} · ${tenkaElements[character.element] || "未知属性"} · ${tenkaRoles[character.role] || "未知职业"}</span>
      <em class="bond-badge ${state ? "" : "muted"}">${status}</em>
    </button>
  `;
}

function createSearchTeamCard(team, index) {
  const ids = team.compIds || parseComp(team.compstr);
  const sortMode = Number(tenkaSearchSort);
  const rankLabel = sortMode === 2 && team.create_at ? formatTime(team.create_at)
    : sortMode === 3 && team.update_at ? formatTime(team.update_at)
      : `#${index + 1}`;
  const score = searchTeamScoreText(team);
  return `
    <article class="tenka-team-card search-team-card" data-tenka-search-team-detail="${team.id}" role="button" tabindex="0">
      <div class="search-team-head">
        <div>
          <span class="chip blue">${rankLabel}</span>
          <h3>${translateTeamName(team.name)}</h3>
          <p>${score}</p>
        </div>
        <button type="button" data-tenka-favorite="${team.id}">${tenkaFavoriteTeamIds.has(team.id) ? "已收藏" : "收藏"}</button>
      </div>
      <div class="search-team-members">
        ${ids.map((id, idx) => createSearchTeamMember(id, idx === 0)).join("")}
      </div>
      <div class="meta-row">
        <span>#${team.id}</span>
        ${team.create_at ? `<span>注册 ${formatTime(team.create_at)}</span>` : ""}
        ${team.update_at ? `<span>更新 ${formatTime(team.update_at)}</span>` : ""}
      </div>
    </article>
  `;
}

function createSearchTeamMember(id, isLeader) {
  const ch = charById(id);
  return `
    <span class="search-team-member element-${ch?.element ?? "none"}">
      <span class="search-member-avatar">
        <img src="${charImg(id)}" alt="${ch?.name || id}" />
        ${isLeader ? `<em>HP ${ch?.hpUp || 0}</em>` : ""}
      </span>
      <strong>${ch?.name || id}</strong>
      <small>${tenkaRoles[ch?.role] || "未知"}</small>
    </span>
  `;
}

function searchTeamScoreText(team) {
  if (Number(tenkaSearchSort) === 0 && typeof team.ranking === "number") return `虚数+ ${team.ranking.toFixed(0)} 回合`;
  if (Number(tenkaSearchSort) === 4) return `13 回合伤害 ${formatScore(team.vote || 0)}（羁绊 1）`;
  if (Number(tenkaSearchSort) === 2 || Number(tenkaSearchSort) === 3) {
    return team.recommend > 0 ? `13 回合伤害 ${formatScore(team.recommend)}` : `13 回合伤害 ${formatScore(team.vote || 0)}（羁绊 1）`;
  }
  return `13 回合伤害 ${formatScore(team.recommend || team.vote || team.score || 0)}`;
}

function renderTenkaControlBar() {
  return `
    <div class="tenka-controls">
      <input id="tenkaKeywordInput" type="search" placeholder="搜索角色" value="${escapeHtml(tenkaSearchKeyword)}" />
      <select id="tenkaRaritySelect">${["全部", 3, 2, 1, 0].map((v) => `<option value="${v}" ${String(v) === String(tenkaSearchRarity) ? "selected" : ""}>${tenkaRarityLabels[v] || v}</option>`).join("")}</select>
      <select id="tenkaElementSelect">${["全部", ...tenkaElements].map((v) => `<option ${v === tenkaSearchElement ? "selected" : ""}>${v}</option>`).join("")}</select>
      <select id="tenkaRoleSelect">${["全部", ...tenkaRoles].map((v) => `<option ${v === tenkaSearchRole ? "selected" : ""}>${v}</option>`).join("")}</select>
    </div>
  `;
}

function renderTenkaRecommendTool() {
  const charState = renderAsyncState("characters", "角色");
  const recommendState = renderAsyncState("recommend", "推荐队伍池");
  const filteredCharacters = getFilteredCharacters();
  const resultHtml = renderTenkaRecommendResults();
  const outputHtml = recommendState || resultHtml;
  return `
    <section class="soft-card tenka-tool-head recommend-tool-head">
      <div class="block-title">
        <div>
          <span class="chip green">本地推荐引擎</span>
          <h2>队伍推荐</h2>
        </div>
        <div class="selected-tags compact">
          <span class="chip blue">已拥有：${tenkaOwnedIds.length}</span>
          <span class="chip green">必选：${tenkaRequiredIds.length}</span>
          <span class="chip purple">排除：${tenkaExcludedIds.length}</span>
        </div>
      </div>
      <p>读取本站本地队伍池与本站公式文件，按拥有角色、羁绊、血量加成、Boss 属性和伤害门槛计算推荐。</p>
      <div class="tenka-controls recommend-controls">
        <select id="tenkaDeckCount" aria-label="推荐队伍数量">${[1, 2, 3, 4].map((n) => `<option value="${n}" ${n === tenkaDeckCount ? "selected" : ""}>推荐 ${n} 队</option>`).join("")}</select>
        <select id="tenkaRecommendHpUp" aria-label="队长 HP 加成">${[50, 45, 40, 35, 30, 25, 20, 15, 10, 0].map((n) => `<option value="${n}" ${n === tenkaRecommendHpUp ? "selected" : ""}>队长 HP ${n}%+</option>`).join("")}</select>
        <input id="tenkaRecommendFit" type="search" inputmode="numeric" placeholder="最低伤害，留空自动" value="${tenkaRecommendFitText}" />
        <select id="tenkaRecommendBossElement" aria-label="Boss 属性">${[
          ["none", "无指定 Boss 属性"],
          ["fire", "火属性 Boss"],
          ["water", "水属性 Boss"],
          ["wind", "风属性 Boss"],
          ["light", "光属性 Boss"],
          ["dark", "暗属性 Boss"],
        ].map(([key, label]) => `<option value="${key}" ${key === tenkaRecommendBossElement ? "selected" : ""}>${label}</option>`).join("")}</select>
        <label class="inline-check"><input id="tenkaRecommendHitAll" type="checkbox" ${tenkaRecommendHitAll ? "checked" : ""} />每回合全体受击</label>
      </div>
      ${renderTenkaControlBar()}
      <div class="selected-tags">
        <span class="chip blue">队伍池：${tenkaRecommendRows.length || 0}</span>
        <span class="chip green">角色池：${tenkaCharacters.length || 0}</span>
        <span class="chip purple">筛选后：${filteredCharacters.length}</span>
      </div>
      ${renderTenkaRecommendStatus()}
      <div class="mini-actions">
        <button id="tenkaRunRecommend" type="button" ${tenkaRecommendStatus === "loading" ? "disabled" : ""}>${tenkaRecommendStatus === "loading" ? "计算中" : "开始计算"}</button>
        <button class="secondary-action" id="tenkaClearRecommend" type="button">清空条件</button>
      </div>
    </section>
    ${renderSelectedRecommendCharacters()}
    <div class="recommend-simulator-layout ${outputHtml ? "has-results" : ""}">
      <section class="tenka-character-grid compact recommend-picker-grid" data-tenka-scroll-key="recommend-picker">${charState || filteredCharacters.map(createRecommendCharacterTile).join("") || emptyState("没有匹配角色")}</section>
      ${outputHtml ? `<section class="tenka-team-list recommend-output-panel" data-tenka-scroll-key="recommend-output">${outputHtml}</section>` : ""}
    </div>
  `;
}

function createRecommendCharacterTile(character) {
  const isOwned = tenkaOwnedIds.includes(character.id);
  const isRequired = tenkaRequiredIds.includes(character.id);
  const isExcluded = tenkaExcludedIds.includes(character.id);
  const state = isExcluded ? "banned" : isRequired ? "required" : isOwned ? "selected" : "";
  const bond = tenkaOwnedBonds[character.id] || 1;
  return `
    <button class="tenka-character recommend-character ${state ? `state-${state}` : ""}" data-tenka-recommend-toggle="${character.id}">
      <span class="recommend-avatar-wrap"><img src="${charImg(character.id)}" alt="${character.name}" /></span>
      <strong>${character.name}</strong>
      <span>${tenkaRarityLabels[character.rarity] || character.rarity} · ${tenkaElements[character.element] || "未知属性"} · ${tenkaRoles[character.role] || "未知职业"}</span>
      ${isOwned ? `<em class="bond-badge">羁绊 ${bond}</em>` : `<em class="bond-badge muted">点击加入</em>`}
    </button>
  `;
}

function renderSelectedRecommendCharacters() {
  if (!tenkaOwnedIds.length) return "";
  return `
    <section class="soft-card selected-character-panel recommend-lineup-panel">
      <div class="block-title">
        <h2>推荐队伍条件</h2>
        <span>已选角色可超过 5 名，点击已选角色可切换羁绊</span>
      </div>
      <div class="recommend-lineup-slots">
        ${tenkaOwnedIds.map((id) => {
          const ch = charById(id);
          const bond = tenkaOwnedBonds[id] || 1;
          return `
            <article class="recommend-lineup-slot ${tenkaRequiredIds.includes(id) ? "required" : ""} ${tenkaExcludedIds.includes(id) ? "excluded" : ""}" data-tenka-recommend-bond="${id}" title="点击切换羁绊">
              <div class="lineup-avatar-box">
                <img src="${charImg(id)}" alt="${ch?.name || id}" />
                <span class="bond-corner">${formatBondBadge(bond)}</span>
              </div>
              <strong>${ch?.name || id}</strong>
              <div class="mini-actions">
                <button type="button" data-tenka-recommend-required="${id}" class="${tenkaRequiredIds.includes(id) ? "active" : ""}">必选</button>
                <button type="button" data-tenka-recommend-excluded="${id}" class="${tenkaExcludedIds.includes(id) ? "active danger" : ""}">排除</button>
                <button type="button" data-tenka-recommend-remove="${id}">移除</button>
              </div>
            </article>
          `;
        }).join("")}
      </div>
    </section>
  `;
}

function formatBondBadge(bond) {
  return ["", "I", "II", "III", "IV", "V"][Number(bond)] || String(bond);
}

function renderTenkaRecommendStatus() {
  if (!tenkaRecommendMessage) return "";
  const statusClass = tenkaRecommendStatus === "error" ? "warning" : tenkaRecommendStatus === "success" ? "success" : "";
  const progress = tenkaRecommendStatus === "loading" ? `<div class="recommend-progress"><span style="width:${Math.max(2, Math.min(100, tenkaRecommendProgress))}%"></span></div>` : "";
  return `<div id="tenkaRecommendStatus" class="assistant-result ${statusClass}">${tenkaRecommendMessage}${progress}</div>`;
}

function renderTenkaRecommendResults() {
  if (tenkaRecommendStatus === "loading") return "";
  if (tenkaRecommendResults.length) return tenkaRecommendResults.map(createRecommendResultCard).join("");
  if (tenkaRecommendStatus === "success") return `<section class="soft-card recommend-compact-state"><strong>当前条件暂无推荐</strong><span>请降低血量或伤害门槛，也可以减少必选和排除条件。</span></section>`;
  return "";
}

function createRecommendResultCard(result) {
  const teams = result.teams || [result];
  const title = teams.length > 1 ? `${teams.length} 队组合` : translateTeamName(teams[0].name);
  const score = teams.reduce((sum, team) => sum + Number(team.fit13t || 0), 0);
  return `
    <article class="tenka-team-card recommend-result-card">
      <div>
        <span class="chip blue">${teams.length > 1 ? "多队推荐" : `#${teams[0].id}`}</span>
        <h3>${title}</h3>
        <p>13 回合伤害 ${formatScore(score)}</p>
      </div>
      <div class="recommend-team-stack">
        ${teams.map((team, index) => createRecommendTeamSummary(team, index + 1)).join("")}
      </div>
    </article>
  `;
}

function createRecommendTeamSummary(team, index) {
  return `
    <section class="recommend-team-summary">
      <div class="block-title">
        <h4>${index}. ${translateTeamName(team.name)}</h4>
        <span>${formatScore(team.fit13t || team.score || 0)}</span>
      </div>
      <div class="tenka-team-members">
        ${team.compIds.map((id, idx) => {
          const ch = charById(id);
          const bond = team.bonds?.[idx] || tenkaOwnedBonds[id] || 1;
          return `<span><img src="${charImg(id)}" alt="${ch?.name || id}" />${ch?.name || id}<small>羁绊 ${bond}</small></span>`;
        }).join("")}
      </div>
    </section>
  `;
}

function tenkaRecommendBossElementValue() {
  const map = { none: -1, fire: 0, water: 1, wind: 2, light: 3, dark: 4 };
  return map[tenkaRecommendBossElement] ?? -1;
}

function parseTenkaRecommendFit() {
  const raw = String(tenkaRecommendFitText || "").trim();
  if (!raw) return -1;
  const compact = raw.replace(/,/g, "").replace(/\s+/g, "");
  if (/^\d+(\.\d+)?亿$/.test(compact)) return Number(compact.replace("亿", "")) * 100000000;
  if (/^\d+(\.\d+)?万$/.test(compact)) return Number(compact.replace("万", "")) * 10000;
  const value = Number(compact);
  return Number.isFinite(value) ? value : NaN;
}

function getTenkaTeamBonds(team) {
  return team.compIds.map((id) => tenkaOwnedBonds[id] || 1);
}

function tenkaHasSameBond(bonds, value) {
  return bonds.length === 5 && bonds.every((bond) => Number(bond) === value);
}

function normalizeTenkaCommandToken(token) {
  const raw = String(token || "").trim();
  const normalizedAction = {
    "\uD3C9": "\uD3C9",
    "\uAD81": "\uAD81",
    "\uBC29": "\uBC29",
    "\u666E": "\uD3C9",
    "\u5E73": "\uD3C9",
    "\u653B": "\uD3C9",
    "\u5927": "\uAD81",
    "\u62DB": "\uAD81",
    "\u5965": "\uAD81",
    "\u9632": "\uBC29",
    "\u5B88": "\uBC29",
  };
  const match = raw.match(/([1-5])\s*([\uD3C9\uAD81\uBC29\u666E\u5E73\u653B\u5927\u62DB\u5965\u9632\u5B88])/u);
  return match ? `${match[1]}${normalizedAction[match[2]]}` : "";
}

function setCommandCustom(idList, command, bondList) {
  if (Array.isArray(command)) {
    return command.map((item) => normalizeTenkaCommandToken(Array.isArray(item) ? item.join("") : item)).filter(Boolean);
  }

  const source = String(command || "");
  const tokens = [];
  const pattern = /([1-5])\s*([\uD3C9\uAD81\uBC29\u666E\u5E73\u653B\u5927\u62DB\u5965\u9632\u5B88])/gu;
  let match = pattern.exec(source);
  const normalizedAction = {
    "\uD3C9": "\uD3C9",
    "\uAD81": "\uAD81",
    "\uBC29": "\uBC29",
    "\u666E": "\uD3C9",
    "\u5E73": "\uD3C9",
    "\u653B": "\uD3C9",
    "\u5927": "\uAD81",
    "\u62DB": "\uAD81",
    "\u5965": "\uAD81",
    "\u9632": "\uBC29",
    "\u5B88": "\uBC29",
  };
  while (match) {
    tokens.push(`${match[1]}${normalizedAction[match[2]]}`);
    match = pattern.exec(source);
  }
  return tokens;
}

function calculateTeamFit13t(team, limitFit, bossElement, optionList) {
  const bonds = getTenkaTeamBonds(team);
  if (bossElement === -1 && tenkaRecommendHitAll) {
    if (limitFit >= 0 && Number(team.recommend || 0) > 0 && limitFit > Number(team.recommend || 0)) return -1;
    if (tenkaHasSameBond(bonds, 5) && Number(team.recommend || 0) > 0) return Number(team.recommend);
    if (tenkaHasSameBond(bonds, 1) && Number(team.vote || 0) > 0) return Number(team.vote);
  }
  if (typeof autoCalc !== "function") return Number(team.recommend || team.vote || team.score || 0);
  try {
    hitAll = tenkaRecommendHitAll;
    return Number(autoCalc(team.compIds, team.description, bonds, bossElement, optionList)) || 0;
  } catch (error) {
    console.warn("Tenka recommend calculation failed", {
      teamId: team.id,
      compIds: team.compIds,
      bonds,
      error,
    });
    return 0;
  }
}

function checkTenkaRecommendOption(team) {
  const option = tenkaRecommendOptionList;
  if (!option.some((item) => Number(item) !== 0)) return true;
  const target = Number(option[0] || 0);
  const sign = Number(option[1] || 0);
  const count = Number(option[2] || 0);
  if (!count) return true;
  const actual = team.compIds.reduce((sum, id) => {
    const ch = charById(id);
    if (!ch) return sum;
    if (target <= 4) return sum + (Number(ch.role) === target ? 1 : 0);
    return sum + (Number(ch.element) === target - 5 ? 1 : 0);
  }, 0);
  if (sign === 0) return actual === count;
  if (sign === 1) return actual >= count;
  if (sign === 2) return actual <= count;
  if (sign === 3) return actual > count;
  if (sign === 4) return actual < count;
  return true;
}

function updateTenkaRecommendProgress(message, progress) {
  tenkaRecommendMessage = message;
  tenkaRecommendProgress = progress;
  const status = document.querySelector("#tenkaRecommendStatus");
  if (status) {
    status.innerHTML = `${message}<div class="recommend-progress"><span style="width:${Math.max(2, Math.min(100, progress))}%"></span></div>`;
  }
}

async function buildTenkaRecommendCandidates(limitFit, bossElement, runId) {
  const owned = new Set(tenkaOwnedIds);
  const required = new Set(tenkaRequiredIds);
  const excluded = new Set(tenkaExcludedIds);
  const optionList = tenkaRecommendOptionList.some((item) => Number(item) !== 0) ? tenkaRecommendOptionList.map(Number) : null;
  const candidates = [];
  const total = tenkaRecommendRows.length || 1;
  for (let index = 0; index < tenkaRecommendRows.length; index += 1) {
    if (tenkaRecommendRunId !== runId) return [];
    if (index % 1200 === 0) {
      updateTenkaRecommendProgress(`正在扫描本地队伍池 ${index + 1} / ${total}，已匹配 ${candidates.length} 个队伍...`, 42 + Math.round((index / total) * 42));
      await new Promise((resolve) => setTimeout(resolve, 0));
    }
    const team = tenkaRecommendRows[index];
    const leader = charById(team.compIds[0]);
    if ((leader?.hpUp || 0) < tenkaRecommendHpUp) continue;
    if (!team.compIds.every((id) => owned.has(id))) continue;
    if ([...required].some((id) => !team.compIds.includes(id))) continue;
    if (team.compIds.some((id) => excluded.has(id))) continue;
    if (!checkTenkaRecommendOption(team)) continue;
    const fit13t = calculateTeamFit13t(team, limitFit, bossElement, optionList);
    if (limitFit >= 0 && fit13t < limitFit) continue;
    candidates.push({ ...team, fit13t, bonds: getTenkaTeamBonds(team) });
  }
  updateTenkaRecommendProgress(`正在整理 ${candidates.length} 个候选队伍...`, 88);
  await new Promise((resolve) => setTimeout(resolve, 0));
  return candidates.sort((a, b) => b.fit13t - a.fit13t);
}

function buildTenkaRecommendBundles(candidates) {
  if (tenkaDeckCount <= 1) {
    return candidates.slice(0, 20).map((team) => ({ teams: [team], score: team.fit13t }));
  }
  const limitByDeck = { 2: 420, 3: 220, 4: 140 };
  const pool = candidates.slice(0, limitByDeck[tenkaDeckCount] || 180);
  const results = [];
  const selected = [];
  const used = new Set();

  function walk(start, score) {
    if (selected.length === tenkaDeckCount) {
      results.push({ teams: selected.slice(), score });
      results.sort((a, b) => b.score - a.score);
      if (results.length > 30) results.length = 30;
      return;
    }
    for (let i = start; i < pool.length; i += 1) {
      const team = pool[i];
      if (team.compIds.some((id) => used.has(id))) continue;
      team.compIds.forEach((id) => used.add(id));
      selected.push(team);
      walk(i + 1, score + team.fit13t);
      selected.pop();
      team.compIds.forEach((id) => used.delete(id));
    }
  }

  walk(0, 0);
  return results.slice(0, 20);
}

async function runTenkaRecommendation() {
  const limitFit = parseTenkaRecommendFit();
  if (!Number.isFinite(limitFit)) {
    tenkaRecommendStatus = "error";
    tenkaRecommendMessage = "最低伤害只能填写数字、万或亿。";
    renderTenkaToolContent();
    return;
  }
  if (!tenkaOwnedIds.length) {
    tenkaRecommendStatus = "error";
    tenkaRecommendMessage = "请先选择你已拥有的角色。";
    renderTenkaToolContent();
    return;
  }

  const runId = Date.now();
  tenkaRecommendRunId = runId;
  tenkaRecommendStatus = "loading";
  tenkaRecommendMessage = "正在加载本站队伍池并按本地公式计算...";
  tenkaRecommendProgress = 8;
  tenkaRecommendResults = [];
  renderTenkaToolContent();

  try {
    await ensureTenkaCharacters();
    await ensureTenkaRecommendTeams();
    if (tenkaRecommendRunId !== runId) return;
    tenkaRecommendProgress = 42;
    tenkaRecommendMessage = "正在计算 13 回合伤害与多队组合...";
    renderTenkaToolContent();
    await new Promise((resolve) => setTimeout(resolve, 20));
    const candidates = await buildTenkaRecommendCandidates(limitFit, tenkaRecommendBossElementValue(), runId);
    if (tenkaRecommendRunId !== runId) return;
    const results = buildTenkaRecommendBundles(candidates);
    if (tenkaRecommendRunId !== runId) return;
    tenkaRecommendResults = results;
    tenkaRecommendStatus = "success";
    tenkaRecommendProgress = 100;
    tenkaRecommendMessage = results.length ? `计算完成，找到 ${candidates.length} 个可用队伍，展示前 ${results.length} 个结果。` : "计算完成，当前条件下没有可用队伍。";
  } catch (error) {
    tenkaRecommendStatus = "error";
    tenkaRecommendMessage = error.message || "推荐计算失败";
  }
  renderTenkaToolContent();
}

function renderTenkaRegisterSelectedPanel() {
  const content = tenkaRegisterIds.length
    ? tenkaRegisterIds.map((id, index) => {
      const ch = charById(id);
      return `
        <article class="recommend-lineup-slot sim-lineup-slot register-lineup-slot">
          <span class="slot-index">${index + 1}号位</span>
          <div class="lineup-avatar-box">
            <img src="${charImg(id)}" alt="${ch?.name || id}" />
          </div>
          <strong>${ch?.name || id}</strong>
          <span>${tenkaRoles[ch?.role] || "未知职业"}</span>
          <div class="mini-actions">
            <button type="button" data-tenka-register-remove="${id}">移除</button>
          </div>
        </article>
      `;
    }).join("")
    : `
      <article class="recommend-lineup-slot sim-lineup-slot register-lineup-slot empty">
        <span class="slot-index">待选择</span>
        <div class="lab-slot-empty">+</div>
        <strong>请选择角色</strong>
        <span>需要 5 名角色</span>
      </article>
    `;

  return `
    <section class="soft-card selected-character-panel recommend-lineup-panel sim-lineup-panel register-lineup-panel">
      <div class="block-title">
        <h2>注册队伍</h2>
        <span>已选择 ${tenkaRegisterIds.length} / 5 名角色，按选择顺序保存到本站队伍库</span>
      </div>
      <div class="recommend-lineup-slots sim-lineup-slots register-lineup-slots">${content}</div>
    </section>
  `;
}

function renderTenkaRegisterTool() {
  const state = renderAsyncState("characters", "角色");
  const filteredCharacters = getFilteredCharacters();
  const statusHtml = tenkaRegisterMessage
    ? `<div class="assistant-result ${tenkaRegisterStatus === "error" ? "warning" : tenkaRegisterStatus === "success" ? "success" : ""}">${tenkaRegisterMessage}</div>`
    : "";
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip purple">Register</span>
      <h2>注册</h2>
      <p>按属性、定位、稀有度和关键字筛选本站角色，选择 5 名角色后保存到本站本地队伍库。</p>
      ${renderTenkaControlBar()}
      <div class="selected-tags">
        <span class="chip blue">已选：${tenkaRegisterIds.map((id) => charById(id)?.name).join(" / ") || "无"}</span>
        <span class="chip green">${tenkaRegisterIds.length} / 5</span>
      </div>
      ${statusHtml}
      <div class="mini-actions">
        <button id="tenkaSubmitRegister" type="button" ${tenkaRegisterStatus === "loading" ? "disabled" : ""}>${tenkaRegisterStatus === "loading" ? "保存中" : "保存队伍"}</button>
        <button id="tenkaCopyRegister" type="button">复制组合 ID</button>
        <button id="tenkaClearRegister" type="button">清空选择</button>
      </div>
    </section>
    ${renderTenkaRegisterSelectedPanel()}
    ${state || `<section class="tenka-character-grid compact" data-tenka-scroll-key="register-picker">${filteredCharacters.map((ch) => createCharacterTile(ch, tenkaRegisterIds.includes(ch.id) ? "selected" : "", "tenka-register-toggle")).join("") || emptyState("没有匹配角色")}</section>`}
  `;
}

async function submitTenkaRegisterDeck() {
  if (tenkaRegisterIds.length !== 5) {
    tenkaRegisterStatus = "error";
    tenkaRegisterMessage = "请选择 5 名角色后再登记。";
    renderTenkaToolContent();
    return;
  }

  tenkaRegisterStatus = "loading";
  tenkaRegisterMessage = "正在保存到本站本地队伍库...";
  renderTenkaToolContent();

  try {
    const leader = charById(tenkaRegisterIds[0]);
    const now = new Date();
    const stamp = `${String(now.getFullYear()).slice(2)}/${String(now.getMonth() + 1).padStart(2, "0")}/${String(now.getDate()).padStart(2, "0")} ${String(now.getHours()).padStart(2, "0")}:${String(now.getMinutes()).padStart(2, "0")}:${String(now.getSeconds()).padStart(2, "0")}`;
    const deck = normalizeTenkaTeam({
      id: Number(`${Date.now()}`.slice(-9)),
      name: `${leader?.name || "浮生"}本地队`,
      compstr: tenkaRegisterIds.join(" "),
      compIds: [...tenkaRegisterIds],
      description: "本站本地保存队伍",
      ranking: 0,
      recommend: 0,
      vote: 0,
      creator: "local",
      updater: "local",
      create_at: stamp,
      update_at: stamp,
      localOnly: true,
    });
    saveLocalTenkaDeck(deck);
    tenkaRecommendRows = [deck, ...tenkaRecommendRows.filter((item) => item.id !== deck.id)];
    tenkaTeams = [deck, ...tenkaTeams.filter((item) => item.id !== deck.id)];
    tenkaTotalCount = Math.max(tenkaTotalCount, tenkaRecommendRows.length);
    tenkaRegisterStatus = "success";
    tenkaRegisterMessage = `保存成功，本地队伍 ID：${deck.id}`;
  } catch (error) {
    tenkaRegisterStatus = "error";
    tenkaRegisterMessage = `保存失败：${error.message || "本地存储暂时不可用"}`;
  }
  renderTenkaToolContent();
}

function renderBondControls(prefix, bonds) {
  return `
    <div class="tenka-bond-controls">
      ${bonds.map((bond, index) => `
        <label>
          <span>${index + 1}号羁绊</span>
          <select data-${prefix}-bond="${index}">
            ${[1, 2, 3, 4, 5].map((value) => `<option value="${value}" ${value === bond ? "selected" : ""}>${value}</option>`).join("")}
          </select>
        </label>
      `).join("")}
    </div>
  `;
}

function syncTenkaSimulatorBonds() {
  tenkaSimulatorBonds = Array.from({ length: 5 }, (_, index) => Number(tenkaSimulatorBonds[index]) || 5);
}

function buildTenkaSimulatorUrl() {
  syncTenkaSimulatorBonds();
  return `${TENKA_LOCAL_SIMULATOR_BASE}/?list=${encodeURIComponent(tenkaSimulatorIds.join(","))}&bond=${encodeURIComponent(tenkaSimulatorBonds.slice(0, 5).join(","))}&_ts=${Date.now()}`;
}

function renderTenkaSimulatorCharacterTile(character) {
  const selectedIndex = tenkaSimulatorIds.indexOf(character.id);
  const isSelected = selectedIndex >= 0;
  const bond = isSelected ? tenkaSimulatorBonds[selectedIndex] || 5 : 5;
  return `
    <button class="tenka-character recommend-character sim-character ${isSelected ? "state-selected" : ""}" data-tenka-sim-toggle="${character.id}">
      <span class="recommend-avatar-wrap"><img src="${charImg(character.id)}" alt="${character.name}" /></span>
      <strong>${character.name}</strong>
      <span>${tenkaRarityLabels[character.rarity] || character.rarity} · ${tenkaRoles[character.role] || "未知职业"}</span>
      <em class="bond-badge ${isSelected ? "" : "muted"}">${isSelected ? `${selectedIndex + 1}号位 · 羁绊 ${bond}` : "点击选择"}</em>
    </button>
  `;
}

function renderTenkaSimulatorSelectedPanel() {
  const content = tenkaSimulatorIds.length
    ? tenkaSimulatorIds.map((id, index) => {
      const ch = charById(id);
      const bond = tenkaSimulatorBonds[index] || 5;
      return `
        <article class="recommend-lineup-slot sim-lineup-slot" data-tenka-sim-cycle-bond="${index}" title="点击切换羁绊">
          <div class="lineup-avatar-box">
            <img src="${charImg(id)}" alt="${ch?.name || id}" />
            <span class="bond-corner">${formatBondBadge(bond)}</span>
          </div>
          <strong>${ch?.name || id}</strong>
          <span>${index + 1}号位</span>
          <div class="mini-actions">
            <button type="button" data-tenka-sim-remove="${id}">移除</button>
          </div>
        </article>
      `;
    }).join("")
    : `
      <article class="recommend-lineup-slot sim-lineup-slot empty">
        <span class="slot-index">待选择</span>
        <div class="lab-slot-empty">+</div>
        <strong>请选择角色</strong>
        <span>需要 5 名角色</span>
      </article>
    `;

  return `
    <section class="soft-card selected-character-panel recommend-lineup-panel sim-lineup-panel">
      <div class="block-title">
        <h2>模拟器队伍</h2>
        <span>已选角色需 5 名，点击已选角色可切换羁绊</span>
      </div>
      <div class="recommend-lineup-slots sim-lineup-slots">${content}</div>
    </section>
  `;
}

function renderTenkaSimulatorToolLegacyUnused() {
  syncTenkaSimulatorBonds();
  const filteredCharacters = getFilteredCharacters();
  const charState = renderAsyncState("characters", "角色");
  const engineSrc = tenkaSimulatorEngineSrc || buildTenkaSimulatorUrl();
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip blue">本地公式</span>
      <h2>模拟器</h2>
      <p>选择 5 名角色并设置羁绊值后进入项目内置模拟器。伤害、回合、Boss HP 和动作按钮使用已搬入本项目的公式文件计算，界面适配浮生社区风格。</p>
      <div class="selected-tags"><span class="chip blue">已选：${selected.map((ch) => ch.name).join(" / ") || "无"}</span></div>
      ${renderBondControls("tenka-sim", tenkaSimulatorBonds)}
      <div class="mini-actions"><button id="tenkaStartSim" type="button">${tenkaSimulatorStarted ? "重新开始" : "开始测试"}</button><button id="tenkaResetSim" type="button">重置</button></div>
    </section>
    ${tenkaSimulatorStarted ? `
      <section class="soft-card tenka-engine-panel">
        <div class="block-title"><h2>本地模拟器</h2><span class="chip green">真实计算</span></div>
        <iframe id="tenkaSimulatorFrame" src="${engineSrc}" title="tenka simulator" class="tenka-engine-frame"></iframe>
      </section>
    ` : `${charState || `<div class="tenka-character-grid">${tenkaCharacters.map((ch) => createCharacterTile(ch, tenkaSimulatorIds.includes(ch.id) ? "selected" : "", "tenka-sim-toggle")).join("")}</div>`}`}
  `;
}

function renderTenkaSimulatorTool() {
  syncTenkaSimulatorBonds();
  const charState = renderAsyncState("characters", "角色");
  const filteredCharacters = getFilteredCharacters();
  const engineSrc = tenkaSimulatorEngineSrc || buildTenkaSimulatorUrl();
  return `
    <section class="soft-card tenka-tool-head simulator-tool-head">
      <span class="chip blue">本地公式</span>
      <h2>模拟器</h2>
      <p>选择 5 名角色并设置羁绊值后进入项目内置模拟器。已选角色使用队伍卡片展示，点击已选卡片可直接切换羁绊。</p>
      <div class="selected-tags">
        <span class="chip blue">已选：${tenkaSimulatorIds.length} / 5</span>
        <span class="chip green">点击角色卡片选择</span>
        <span class="chip purple">点击已选队伍卡片切换羁绊</span>
      </div>
      <div class="mini-actions">
        <button id="tenkaStartSim" type="button">${tenkaSimulatorStarted ? "重新开始" : "开始测试"}</button>
        <button id="tenkaResetSim" type="button">重置</button>
      </div>
    </section>
    ${renderTenkaSimulatorSelectedPanel()}
    ${tenkaSimulatorStarted ? `
      <section class="soft-card tenka-engine-panel">
        <div class="block-title"><h2>本地模拟器</h2><span class="chip green">真实计算</span></div>
        <iframe id="tenkaSimulatorFrame" src="${engineSrc}" title="tenka simulator" class="tenka-engine-frame"></iframe>
      </section>
    ` : `${charState || `<section class="tenka-character-grid compact recommend-picker-grid sim-character-grid" data-tenka-scroll-key="simulator-picker">${filteredCharacters.map(renderTenkaSimulatorCharacterTile).join("") || emptyState("没有匹配角色")}</section>`}`}
  `;
}

function clampLabPercent(value) {
  const normalized = Number(value);
  if (!Number.isFinite(normalized)) return 0;
  return Math.max(0, Math.min(100, normalized));
}

function getTenkaLabBossHp() {
  const preset = tenkaLabBossPresets.find(([key]) => key === tenkaLabBossPreset);
  if (preset && preset[2]) return preset[2];
  return Math.max(1, Math.floor(Number(tenkaLabBossHp) || 10854389981));
}

function getTenkaLabOptionList() {
  return [0, 0, 0, ...tenkaLabDamageReductions.map(clampLabPercent)];
}

function calculateTenkaLabDamage() {
  if (!tenkaLabCommand || tenkaLabIds.length !== 5 || typeof autoCalc !== "function") return null;
  try {
    if (typeof hitAll !== "undefined") hitAll = tenkaLabHitAll;
    return Number(autoCalc(tenkaLabIds, tenkaLabCommand, tenkaLabBonds, Number(tenkaLabBossElement), getTenkaLabOptionList())) || 0;
  } catch (error) {
    console.warn("Tenka lab calculation failed", {
      compIds: tenkaLabIds,
      bonds: tenkaLabBonds,
      bossElement: tenkaLabBossElement,
      options: getTenkaLabOptionList(),
      error,
    });
    return null;
  }
}

function buildTenkaLabSimulatorUrl() {
  const params = new URLSearchParams({
    list: tenkaLabIds.join(","),
    bond: tenkaLabBonds.slice(0, 5).join(","),
    hp: String(getTenkaLabBossHp()),
    el: String(tenkaLabBossElement),
    options: getTenkaLabOptionList().join(","),
    hitAll: tenkaLabHitAll ? "true" : "false",
    gboss: String(tenkaLabSpecialBoss),
    _ts: String(Date.now()),
  });
  if (tenkaLabCommand) params.set("cmd", tenkaLabCommand);
  return `${TENKA_LOCAL_SIMULATOR_BASE}/?${params.toString()}`;
}

function resetTenkaLabSource() {
  tenkaLabCommand = "";
  tenkaLabSourceTeamId = null;
  tenkaLabSourceTeamName = "";
}

function renderTenkaLabCharacterTile(character) {
  const selectedIndex = tenkaLabIds.indexOf(character.id);
  const isSelected = selectedIndex >= 0;
  return `
    <button class="tenka-character recommend-character lab-character ${isSelected ? "state-selected" : ""}" data-tenka-lab-toggle="${character.id}">
      <span class="recommend-avatar-wrap"><img src="${charImg(character.id)}" alt="${character.name}" /></span>
      <strong>${character.name}</strong>
      <span>${tenkaRarityLabels[character.rarity] || character.rarity} · ${tenkaElements[character.element] || "未知属性"} · ${tenkaRoles[character.role] || "未知职业"}</span>
      <em class="bond-badge ${isSelected ? "" : "muted"}">${isSelected ? `${selectedIndex + 1}号位` : "点击选择"}</em>
    </button>
  `;
}

function renderTenkaLabSelectedPanel() {
  const slots = Array.from({ length: 5 }, (_, index) => {
    const id = tenkaLabIds[index];
    const ch = charById(id);
    if (!ch) {
      return `
        <article class="recommend-lineup-slot lab-lineup-slot empty">
          <span class="slot-index">${index + 1}号位</span>
          <div class="lab-slot-empty">+</div>
          <strong>待选择</strong>
          <span>空位</span>
        </article>
      `;
    }
    return `
      <article class="recommend-lineup-slot lab-lineup-slot" draggable="true" data-tenka-lab-selected-id="${id}" data-tenka-lab-cycle-bond="${index}" title="点击切换羁绊，拖拽调整顺序">
        <span class="slot-index">${index + 1}号位</span>
        <div class="lineup-avatar-box">
          <img src="${charImg(id)}" alt="${ch.name}" />
          <span class="bond-corner">${formatBondBadge(tenkaLabBonds[index] || 5)}</span>
        </div>
        <strong>${ch.name}</strong>
        <span>${tenkaRoles[ch.role] || "未知职业"}</span>
        <div class="mini-actions">
          <button type="button" data-tenka-lab-remove="${id}">移除</button>
        </div>
      </article>
    `;
  }).join("");

  return `
    <section class="soft-card selected-character-panel recommend-lineup-panel lab-lineup-panel">
      <div class="block-title">
        <h2>Lab 队伍</h2>
        <span>点击已选角色切换羁绊，拖拽角色可调整出手位置</span>
      </div>
      <div class="recommend-lineup-slots lab-lineup-slots">${slots}</div>
    </section>
  `;
}

function renderTenkaLabOptionControls() {
  return `
    <section class="soft-card lab-option-panel">
      <div class="block-title">
        <h2>Boss 与计算参数</h2>
        <span>参数按原站 Lab 的 HP、属性、受击和减伤项组织</span>
      </div>
      <div class="tenka-controls lab-controls">
        <label>
          <span>Boss HP 模板</span>
          <select id="tenkaLabBossPreset">${tenkaLabBossPresets.map(([key, label]) => `<option value="${key}" ${key === tenkaLabBossPreset ? "selected" : ""}>${label}</option>`).join("")}</select>
        </label>
        <label>
          <span>自定义 HP</span>
          <input id="tenkaLabBossHp" type="number" min="1" step="1" value="${getTenkaLabBossHp()}" ${tenkaLabBossPreset === "custom" ? "" : "disabled"} />
        </label>
        <label>
          <span>Boss 属性</span>
          <select id="tenkaLabBossElement">${tenkaLabBossElementOptions.map(([value, label]) => `<option value="${value}" ${Number(tenkaLabBossElement) === value ? "selected" : ""}>${label}</option>`).join("")}</select>
        </label>
        <label>
          <span>特殊机制</span>
          <select id="tenkaLabSpecialBoss">${tenkaLabSpecialBossOptions.map(([value, label]) => `<option value="${value}" ${String(tenkaLabSpecialBoss) === value ? "selected" : ""}>${label}</option>`).join("")}</select>
        </label>
        <label class="inline-check"><input id="tenkaLabHitAll" type="checkbox" ${tenkaLabHitAll ? "checked" : ""} />每回合全体受击</label>
      </div>
      <div class="lab-option-grid">
        ${tenkaLabDamageOptionLabels.map((label, index) => `
          <label class="lab-option-item">
            <span>${label}</span>
            <input data-tenka-lab-option="${index}" type="number" min="0" max="100" step="1" value="${tenkaLabDamageReductions[index] || 0}" />
            <em>%</em>
          </label>
        `).join("")}
      </div>
    </section>
  `;
}

function renderTenkaLabOptionsView() {
  const selected = tenkaLabIds.map((id) => charById(id)).filter(Boolean);
  const currentDamage = calculateTenkaLabDamage();
  const actionRows = getSearchTeamActionRows({ description: tenkaLabCommand });
  const hp = getTenkaLabBossHp();
  const damageRatio = currentDamage == null ? 0 : Math.max(0, Math.min(100, (currentDamage / hp) * 100));
  return `
    <section class="soft-card tenka-tool-head lab-tool-head">
      <div class="block-title">
        <div>
          <span class="chip purple">Lab 参数页</span>
          <h2>${tenkaLabSourceTeamName || "本站 Lab"}</h2>
        </div>
        <div class="mini-actions">
          <button id="tenkaLabBackSelect" type="button">返回选角</button>
          <button id="tenkaLabOpenSimulator" type="button">进入模拟器</button>
          <button id="tenkaResetLab" type="button">重置</button>
        </div>
      </div>
      <p>已按原站 Lab 流程生成队伍参数。本页保留本站浅色卡片界面，计算使用本项目内置公式文件，不跳转原站。</p>
      <div class="selected-tags compact">
        <span class="chip blue">组合：${tenkaLabIds.join(" ")}</span>
        <span class="chip purple">羁绊：${tenkaLabBonds.join(" / ")}</span>
        ${tenkaLabSourceTeamId ? `<span class="chip green">来源 #${tenkaLabSourceTeamId}</span>` : `<span class="chip green">手动选择</span>`}
      </div>
    </section>

    <section class="soft-card lab-result-panel">
      <div class="lab-result-grid">
        <article><span>Boss HP</span><strong>${formatScore(hp)}</strong></article>
        <article><span>13 回合伤害</span><strong>${currentDamage == null ? "--" : formatScore(currentDamage)}</strong></article>
        <article><span>Boss 属性</span><strong>${tenkaLabBossElementOptions.find(([value]) => value === Number(tenkaLabBossElement))?.[1] || "无属性"}</strong></article>
        <article><span>受击模式</span><strong>${tenkaLabHitAll ? "全体受击" : "不自动受击"}</strong></article>
      </div>
      <div class="lab-damage-bar"><span style="width:${damageRatio}%"></span></div>
      ${currentDamage == null ? `<div class="assistant-result warning">当前队伍没有行动顺序，进入模拟器后可手动测试伤害；从搜索结果队伍进入 Lab 时会自动计算。</div>` : ""}
    </section>

    ${renderTenkaLabSelectedPanel()}
    ${renderBondControls("tenka-lab", tenkaLabBonds)}
    ${renderTenkaLabOptionControls()}

    <section class="soft-card lab-action-panel">
      <div class="block-title">
        <h2>行动顺序</h2>
        <span>${actionRows.length ? `${actionRows.length} 回合记录` : "暂无行动记录"}</span>
      </div>
      ${actionRows.length ? `<ol class="search-action-list">${actionRows.map((line) => `<li>${line}</li>`).join("")}</ol>` : emptyState("手动选择的队伍没有行动顺序，请进入模拟器手动操作。")}
    </section>
  `;
}

function renderTenkaLabTool() {
  const charState = renderAsyncState("characters", "角色");
  if (tenkaLabStarted) return renderTenkaLabOptionsView();
  const selected = tenkaLabIds.map((id) => charById(id)).filter(Boolean);
  const filteredCharacters = getFilteredCharacters();
  return `
    <section class="soft-card tenka-tool-head lab-tool-head">
      <span class="chip purple">本地 Lab</span>
      <h2>Lab</h2>
      <p>对照原站 Lab 改为完整本地流程：选择 5 名角色，设置羁绊与顺序，再进入 Boss 参数页或本站内置模拟器。</p>
      <div class="selected-tags compact">
        <span class="chip blue">已选：${selected.length}/5</span>
        <span class="chip green">筛选后：${filteredCharacters.length}</span>
      </div>
      ${renderBondControls("tenka-lab", tenkaLabBonds)}
      ${renderTenkaControlBar()}
      <div class="mini-actions">
        <button id="tenkaStartLab" type="button" ${tenkaLabIds.length === 5 ? "" : "disabled"}>进入参数页</button>
        <button id="tenkaLabAllBondOne" type="button">全部 1 羁绊</button>
        <button id="tenkaResetLab" type="button">重置</button>
      </div>
    </section>
    ${renderTenkaLabSelectedPanel()}
    ${charState || `<section class="tenka-character-grid compact lab-character-grid" data-tenka-scroll-key="lab-picker">${filteredCharacters.map(renderTenkaLabCharacterTile).join("") || emptyState("没有匹配角色")}</section>`}
  `;
}

function renderTenkaStatsTool() {
  const state = renderAsyncState("stats", "统计");
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip green">本地统计</span>
      <h2>使用统计</h2>
      <p>按本站本地队伍池统计组合数和角色出现次数。本地登记队伍会自动计入样本。</p>
    </section>
    ${state || `
      <div class="tenka-stat-grid">
        <article class="tenka-stat-card"><strong>${formatScore(tenkaStatsMeta.users)}</strong><span>本地登记</span></article>
        <article class="tenka-stat-card"><strong>${formatScore(tenkaStatsMeta.comps)}</strong><span>组合数</span></article>
        <article class="tenka-stat-card"><strong>${formatScore(tenkaStatsMeta.sample)}</strong><span>统计样本</span></article>
      </div>
      <section class="soft-card">
        <div class="block-title"><h2>角色出现次数</h2><span class="chip green">Top ${tenkaStatsRows.length}</span></div>
        <div class="tenka-stat-grid">${tenkaStatsRows.map((item) => `
      <article class="tenka-stat-card">
        <img src="${charImg(item.id)}" alt="${item.name}" />
        <strong>${item.count}</strong>
        <span>${item.name}</span>
      </article>
        `).join("")}</div>
      </section>
    `}
  `;
}

function renderTenkaNoticeTool() {
  const state = renderAsyncState("notice", "提醒");
  const grouped = tenkaNoticeRows.reduce((acc, item) => {
    if (!acc.has(item.month)) acc.set(item.month, []);
    acc.get(item.month).push(item);
    return acc;
  }, new Map());
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip blue">Notice</span>
      <h2>提醒</h2>
      <p>展示本站本地工具更新、修复和数据维护记录。</p>
    </section>
    ${state || `<section class="tenka-notice-list">
      ${[...grouped.entries()].slice(0, 8).map(([month, rows], index) => `
        <article class="soft-card tenka-notice-month">
          <div class="block-title"><h2>${month}</h2><span class="chip ${index === 0 ? "green" : "blue"}">${rows.length} 条</span></div>
          <div class="tenka-note-list">
            ${rows.map((row) => `<p><strong>${row.date}</strong>${row.message}</p>`).join("")}
          </div>
        </article>
      `).join("")}
    </section>`}
  `;
}

function renderTenkaContributorsTool() {
  const state = renderAsyncState("contributors", "贡献者");
  const renderRows = (rows, key) => rows.map((item, index) => `
    <div class="tenka-rank-row"><span>#${index + 1}</span><strong>${item.name || "匿名用户"}</strong><em>${Number(item[key] || 0)}</em></div>
  `).join("");
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip purple">本地贡献</span>
      <h2>♥ 贡献者</h2>
      <p>展示本站当前已搬入的数据、公式和本地队伍库贡献概况。</p>
    </section>
    ${state || `<div class="tenka-two-col">
      <section class="soft-card"><h2>模拟器贡献</h2>${renderRows(tenkaContributors.simulator, "contribution") || emptyState("暂无模拟器贡献数据")}</section>
      <section class="soft-card"><h2>注册贡献</h2>${renderRows(tenkaContributors.register, "addcount") || emptyState("暂无注册贡献数据")}</section>
    </div>`}
  `;
}

function renderTenkaTagsTool() {
  const state = renderAsyncState("characters", "角色");
  const rarityGroups = [3, 2, 1, 0].map((rarity) => ({
    rarity,
    total: tenkaCharacters.filter((item) => item.rarity === rarity).length,
  }));
  return `
    <section class="soft-card tenka-tool-head">
      <span class="chip green">Tags</span>
      <h2>标签</h2>
      <p>标签和角色基础信息直接来自本站本地角色脚本，筛选过程不请求外部资源。</p>
      ${renderTenkaControlBar()}
    </section>
    ${state || `<div class="tenka-stat-grid">${rarityGroups.map((item) => `
      <article class="tenka-stat-card"><strong>${item.total}</strong><span>${tenkaRarityLabels[item.rarity]}</span></article>
    `).join("")}</div><div class="tenka-character-grid">${getFilteredCharacters().map((ch) => createCharacterTile(ch, "", "tenka-character-pick")).join("")}</div>`}
  `;
}

function resetTenkaTeamList() {
  tenkaTeams = [];
  tenkaPage = 0;
  tenkaTotalCount = 0;
  tenkaDataStatus.teams = "idle";
  ensureTenkaTeamList(false);
}

function resetTenkaSearchResult() {
  runTenkaSearchResult();
}

function clearTenkaSearchResult() {
  tenkaSearchHasRun = false;
  tenkaSearchDetailTeamId = null;
  tenkaSearchResults = [];
  tenkaSearchPage = 0;
  tenkaSearchTotalCount = 0;
  tenkaDataStatus.search = "idle";
  renderTenkaToolContent();
}

function refreshTenkaSearchPickerOnly() {
  const grid = document.querySelector(".search-picker-grid");
  if (!grid) return;
  const characterState = renderAsyncState("characters", "瑙掕壊");
  const characters = getFilteredCharacters();
  grid.innerHTML = characterState || characters.map(createSearchCharacterTile).join("") || emptyState("娌℃湁鍖归厤瑙掕壊");
  const output = document.querySelector(".search-output-panel");
  if (output && !tenkaSearchHasRun) {
    output.innerHTML = emptyState("閫夋嫨鏉′欢鍚庯紝鐐瑰嚮涓婃柟鈥滃紑濮嬫悳绱⑩€濆啀鏄剧ず闃熶紞缁撴灉");
  }
}

function runTenkaSearchResult() {
  tenkaSearchHasRun = true;
  tenkaSearchResults = [];
  tenkaSearchPage = 0;
  tenkaSearchTotalCount = 0;
  tenkaDataStatus.search = "idle";
  ensureTenkaSearchResult(false);
}

async function copyTextToClipboard(text) {
  if (!text) return;
  if (navigator.clipboard?.writeText) {
    await navigator.clipboard.writeText(text);
    return;
  }
  const textarea = document.createElement("textarea");
  textarea.value = text;
  document.body.appendChild(textarea);
  textarea.select();
  document.execCommand("copy");
  textarea.remove();
}

function parseEngineNumber(text) {
  return Number(String(text || "").replace(/[^\d]/g, "") || 0);
}

function parseEngineColonNumber(text) {
  const value = String(text || "");
  const idx = value.lastIndexOf(":");
  return parseEngineNumber(idx >= 0 ? value.slice(idx + 1) : value);
}

function getTenkaSimulatorFrame() {
  return document.querySelector("#tenkaSimulatorFrame");
}

function syncTenkaSimulatorState() {
  const frame = getTenkaSimulatorFrame();
  const doc = frame?.contentDocument;
  if (!doc) return;
  const hpText = doc.getElementById("boss-hp")?.textContent || "";
  const hpMatch = hpText.match(/([\d,]+)\s*\(([\d.]+)%\)/);
  tenkaSimState.bossHp = hpMatch ? parseEngineNumber(hpMatch[1]) : parseEngineNumber(hpText);
  tenkaSimState.bossPercent = hpMatch ? Number(hpMatch[2]) : tenkaSimState.bossPercent;
  if (!tenkaSimState.bossMaxHp) tenkaSimState.bossMaxHp = tenkaSimState.bossHp;
  const turnText = doc.getElementById("turn")?.textContent || "";
  const turnMatch = turnText.match(/TURN\s*(\d+)/i);
  tenkaSimState.turn = turnMatch ? Number(turnMatch[1]) : tenkaSimState.turn;
  tenkaSimState.totalDamage = parseEngineNumber(doc.getElementById("cumulative-dmg")?.textContent || "");
  tenkaSimState.normalDamage = parseEngineColonNumber(doc.getElementById("deal")?.textContent || "");
  tenkaSimState.extraDamage = parseEngineColonNumber(doc.getElementById("deal_add")?.textContent || "");
  tenkaSimState.triggerDamage = parseEngineColonNumber(doc.getElementById("deal_atv")?.textContent || "");
  tenkaSimState.dotDamage = parseEngineColonNumber(doc.getElementById("deal_dot")?.textContent || "");
  tenkaSimState.counterDamage = parseEngineColonNumber(doc.getElementById("deal_ref")?.textContent || "");
  tenkaSimulatorFrameReady = true;
  renderTenkaToolContent();
}

function runTenkaSimulatorAction(index, type) {
  const frame = getTenkaSimulatorFrame();
  const win = frame?.contentWindow;
  if (!win) return;
  if (type === "attack" && typeof win.do_atk === "function") win.do_atk(index);
  if (type === "ultimate" && typeof win.do_ult === "function") win.do_ult(index);
  if (type === "defend" && typeof win.do_def === "function") win.do_def(index);
  setTimeout(syncTenkaSimulatorState, 80);
}

function normalizeInviteInput(value) {
  return value.toUpperCase().replace(/[^A-Z0-9]/g, "").slice(0, 6);
}

function renderInviteFeature() {
  const completedCount = assistantInviteCodes.filter((item) => item.completed).length;
  document.querySelector("#inviteStats").textContent = `${completedCount} / ${assistantInviteCodes.length} 已完成`;
  document.querySelectorAll("[data-invite-filter]").forEach((button) => {
    button.classList.toggle("active", button.dataset.inviteFilter === activeInviteFilter);
  });
  const filteredCodes = assistantInviteCodes.filter((item) => {
    if (activeInviteFilter === "completed") return item.completed;
    if (activeInviteFilter === "pending") return !item.completed;
    return true;
  });
  document.querySelector("#assistantInviteCodes").innerHTML = filteredCodes
    .map((item) => {
      const statusClass = item.completed ? "completed" : "pending";
      const status = item.completed ? "已完成" : "未完成";
      return `
        <article class="invite-code-card ${statusClass}">
          <div>
            <strong>${item.code}</strong>
            <span>仅查看</span>
          </div>
          <em>${status}</em>
        </article>
      `;
    })
    .join("") || emptyState("当前状态下没有邀请码");
  updateInviteResult();
}

function updateInviteResult() {
  const input = document.querySelector("#inviteInput");
  const result = document.querySelector("#inviteResult");
  if (!input || !result) return;
  const normalized = normalizeInviteInput(input.value);
  if (input.value !== normalized) input.value = normalized;
  if (!normalized) {
    result.className = "assistant-result";
    result.textContent = "输入邀请码后会显示匹配状态。";
    return;
  }
  if (!/^(?=.*[A-Z])[A-Z0-9]{6}$/.test(normalized)) {
    result.className = "assistant-result warning";
    result.textContent = "邀请码必须为 6 位大写英文或大写英文与数字组合。";
    return;
  }
  const matched = assistantInviteCodes.find((item) => item.code === normalized);
  if (!matched) {
    result.className = "assistant-result warning";
    result.textContent = "未找到这个邀请码，请确认输入是否正确。";
    return;
  }
  result.className = matched.completed ? "assistant-result success" : "assistant-result warning";
  result.textContent = matched.completed ? `${normalized} 已完成，可继续查看记录。` : `${normalized} 尚未完成，请等待对方完成。`;
}

function renderAssistantGuideFeature() {
  const categories = [...new Set(assistantGuideDetails.map((guide) => guide.category))];
  document.querySelector("#assistantGuideCategories").innerHTML = categories
    .map((category) => {
      const count = assistantGuideDetails.filter((guide) => guide.category === category).length;
      return `<button class="${category === activeAssistantGuideCategory ? "active" : ""}" data-assistant-guide-category="${category}">${category}<span>${count}</span></button>`;
    })
    .join("");

  const filtered = assistantGuideDetails.filter((guide) => guide.category === activeAssistantGuideCategory);
  const totalPages = Math.max(1, Math.ceil(filtered.length / assistantGuidePageSize));
  assistantGuidePage = Math.min(Math.max(assistantGuidePage, 1), totalPages);
  const start = (assistantGuidePage - 1) * assistantGuidePageSize;
  const pageItems = filtered.slice(start, start + assistantGuidePageSize);
  const activeGuide = assistantGuideDetails.find((guide) => guide.id === activeAssistantGuideId) || filtered[0] || assistantGuideDetails[0];
  if (!filtered.some((guide) => guide.id === activeGuide.id)) activeAssistantGuideId = filtered[0]?.id || activeGuide.id;

  document.querySelector("#assistantGuideCards").innerHTML = pageItems
    .map((guide) => {
      const tags = guide.tags.map((tag) => `<span class="chip purple">${tag}</span>`).join("");
      return `
        <article class="guide-card ${guide.id === activeAssistantGuideId ? "selected" : ""}" data-assistant-guide-id="${guide.id}" tabindex="0">
          <img src="${guide.image}" alt="${guide.title}" />
          <div>
            <h3>${guide.title}</h3>
            <div class="tag-row">${tags}</div>
            <div class="meta-row"><span>${guide.views} 浏览</span><span>${guide.likes} 赞</span></div>
          </div>
        </article>
      `;
    })
    .join("");

  document.querySelector("#assistantGuidePager").innerHTML = totalPages > 1
    ? `
      <button type="button" ${assistantGuidePage === 1 ? "disabled" : ""} data-assistant-guide-page="${assistantGuidePage - 1}">上一页</button>
      <span>${assistantGuidePage} / ${totalPages}</span>
      <button type="button" ${assistantGuidePage === totalPages ? "disabled" : ""} data-assistant-guide-page="${assistantGuidePage + 1}">下一页</button>
    `
    : "";

  document.querySelector("#assistantRecommendedGuides").innerHTML = assistantGuideDetails
    .slice(0, 4)
    .map((guide) => `<button class="${guide.id === activeAssistantGuideId ? "active" : ""}" data-assistant-guide-id="${guide.id}"><span>${guide.category}</span><strong>${guide.title}</strong></button>`)
    .join("");

  renderAssistantGuideDetail(assistantGuideDetails.find((guide) => guide.id === activeAssistantGuideId) || activeGuide);
}

function renderAssistantGuideDetail(guide) {
  const steps = guide.steps.map((step, index) => `<li><span>${index + 1}</span>${step}</li>`).join("");
  document.querySelector("#assistantGuideDetail").innerHTML = `
    <img src="${guide.image}" alt="${guide.title}" />
    <div>
      <span class="chip green">${guide.category}</span>
      <h2>${guide.title}</h2>
      <p>${guide.summary}</p>
      <ul class="step-list">${steps}</ul>
      <div class="meta-row"><span>${guide.views} 浏览</span><span>${guide.likes} 赞</span><span>访客攻略</span></div>
    </div>
  `;
}

function renderBoomFeature() {
  document.querySelector("#boomFilterGroups").innerHTML = boomTagGroups
    .map((group) => `
      <section class="boom-filter-group">
        <h3>${group.title}</h3>
        <div>
          ${group.options.map((tag) => `<button class="boom-chip ${selectedBoomTags.includes(tag) ? "active" : ""}" data-boom-tag="${tag}">${tag}</button>`).join("")}
        </div>
      </section>
    `)
    .join("");

  document.querySelector("#boomSelectedTags").innerHTML = selectedBoomTags.length
    ? selectedBoomTags.map((tag) => `<span class="chip blue">${tag}</span>`).join("")
    : `<span class="muted-text">尚未选择标签</span>`;

  const { title, rows } = calculateBoomResults();
  boomResultCache = rows;
  document.querySelector("#boomResultTitle").textContent = title;
  document.querySelector("#boomResults").innerHTML = rows.length
    ? rows.map(createBoomResultItem).join("")
    : emptyState("暂无候选结果");
}

function createBoomResultItem(item) {
  const tags = item.tags.map((tag) => `<span>${tag}</span>`).join("");
  return `
    <article class="boom-result-item">
      <div>
        <strong>${item.name}</strong>
        <small>${item.rarity} · ${item.reason}</small>
      </div>
      <div class="boom-result-tags">${tags}</div>
      <em>${item.rate}</em>
    </article>
  `;
}

function applyBoomQuickInput() {
  const input = document.querySelector("#boomQuickInput");
  if (!input) return;
  selectedBoomTags = [];
  for (const char of input.value) {
    const tag = boomQuickTagMap[char];
    if (tag && !selectedBoomTags.includes(tag) && selectedBoomTags.length < 5) {
      selectedBoomTags.push(tag);
    }
  }
  if (activeAssistantFeature === "recruit" && document.querySelector("#tenkaToolContent")) {
    renderTenkaToolContent();
  } else {
    renderBoomFeature();
  }
}

function toggleBoomTag(tag) {
  if (selectedBoomTags.includes(tag)) {
    selectedBoomTags = selectedBoomTags.filter((item) => item !== tag);
  } else if (selectedBoomTags.length < 5) {
    selectedBoomTags = [...selectedBoomTags, tag];
  }
  if (activeAssistantFeature === "recruit" && document.querySelector("#tenkaToolContent")) {
    renderTenkaToolContent();
  } else {
    renderBoomFeature();
  }
}

function calculateBoomResults() {
  if (!selectedBoomTags.length) return { title: "候选结果", rows: [] };
  if (selectedBoomTags.includes("领袖")) {
    const baseTags = selectedBoomTags.filter((tag) => tag !== "领袖");
    const pools = [...combinations(baseTags, 1), ...combinations(baseTags, 2)].filter((group) => group.length);
    const map = new Map();
    for (const group of pools) {
      const found = filterRecruitByTags(group, "SSR", false);
      if (!found.length) continue;
      const probability = 1 / found.length;
      for (const item of found) {
        const previous = map.get(item.id);
        if (!previous || probability > previous.probability) {
          map.set(item.id, {
            ...item,
            probability,
            reason: group.join(" / "),
            rate: `${Math.floor(probability * 100)}%`,
          });
        }
      }
    }
    const rows = [...map.values()].sort((a, b) => b.probability - a.probability);
    return { title: "SSR 候选结果", rows };
  }
  const pools = [
    ...combinations(selectedBoomTags, 1),
    ...combinations(selectedBoomTags, 2),
    ...combinations(selectedBoomTags, 3),
  ];
  const rows = pools
    .map((group) => {
      const found = filterRecruitByTags(group, undefined, true);
      if (!found.length) return null;
      let sr = 0;
      let total = 0;
      for (const item of found) {
        if (item.rarity === "SR") {
          sr += 1;
          total += 1;
        }
        if (item.rarity === "R") total += 10;
        if (item.rarity === "N") total += 30;
      }
      if (!total) return null;
      const probability = sr / total;
      return {
        id: group.join("-"),
        name: "组合",
        rarity: "SR 概率",
        tags: group,
        probability,
        reason: `命中 ${found.length} 个非 SSR 候选`,
        rate: `${decimalPercent(probability * 100)}%`,
      };
    })
    .filter(Boolean)
    .sort((a, b) => b.probability - a.probability);
  return { title: "SR 概率结果", rows };
}

function filterRecruitByTags(tags, rarity, excludeSSR) {
  return recruitCandidates.filter((item) => {
    if (rarity && item.rarity !== rarity) return false;
    if (excludeSSR && item.rarity === "SSR") return false;
    return tags.every((tag) => item.tags.includes(tag));
  });
}

function decimalPercent(num) {
  if (num >= 100) return num.toFixed(0);
  if (num >= 10) return num.toFixed(1);
  return num.toFixed(2);
}

async function copyBoomResults() {
  const resultText = boomResultCache.length
    ? boomResultCache.map((item) => {
      const name = item.name || "组合";
      const rate = item.rate || `${decimalPercent((item.per || 0) * 100)}%`;
      const reason = item.reason || item.cur || "";
      return `${name}｜${rate}｜${reason}`;
    }).join("\n")
    : "暂无候选结果";
  try {
    await navigator.clipboard.writeText(resultText);
    showBoomCopyState("已复制结果");
  } catch {
    showBoomCopyState("复制失败，请手动选择结果内容");
  }
}

function showBoomCopyState(text) {
  const button = document.querySelector("#boomCopyButton");
  if (!button) return;
  const previous = button.textContent;
  button.textContent = text;
  window.setTimeout(() => {
    button.textContent = previous;
  }, 1800);
}

function combinations(arr, n) {
  const result = [];
  const dfs = (start, path) => {
    if (path.length === n) {
      result.push([...path]);
      return;
    }
    for (let i = start; i < arr.length; i += 1) {
      path.push(arr[i]);
      dfs(i + 1, path);
      path.pop();
    }
  };
  if (arr.length >= n) dfs(0, []);
  return result;
}

function renderProfile() {
  document.querySelector("#profileMenu").innerHTML = profileMenu
    .map(([title, desc]) => `<button class="menu-item"><div><strong>${title}</strong><span>${desc}</span></div><span>›</span></button>`)
    .join("");
}

function emptyState(text) {
  return `<section class="soft-card"><h2>${text}</h2><p>请尝试切换分类或调整搜索关键词。</p></section>`;
}

function switchView(view) {
  document.querySelectorAll(".view").forEach((el) => el.classList.remove("active"));
  document.querySelector(`#${view}View`)?.classList.add("active");
  document.querySelectorAll("[data-view]").forEach((el) => {
    el.classList.toggle("active", el.dataset.view === view && el.classList.contains("nav-item"));
  });
  const [eyebrow, title, subtitle] = viewMeta[view] || viewMeta.home;
  document.querySelector("#viewEyebrow").textContent = eyebrow;
  document.querySelector("#viewTitle").textContent = title;
  document.querySelector("#viewSubtitle").textContent = subtitle;
  if (view === "assistant") {
    renderAssistant();
  }
}

function applyInitialRoute() {
  const params = new URLSearchParams(window.location.search);
  const requestedView = params.get("view");
  const requestedAssistant = params.get("assistant");
  const isKnownAssistantFeature = isVisibleTenkaTool(requestedAssistant);

  if (isKnownAssistantFeature) {
    activeAssistantFeature = requestedAssistant;
    switchView("assistant");
    return;
  }

  if (requestedView && viewMeta[requestedView]) {
    switchView(requestedView);
  }
}

document.addEventListener("click", (event) => {
  const viewButton = event.target.closest("[data-view]");
  if (viewButton) {
    switchView(viewButton.dataset.view);
  }

  const guideButton = event.target.closest("[data-guide-category]");
  if (guideButton) {
    activeGuideCategory = guideButton.dataset.guideCategory;
    renderGuideFilters();
    renderGuides();
  }

  const postButton = event.target.closest("[data-post-topic]");
  if (postButton) {
    activePostTopic = postButton.dataset.postTopic;
    renderPostFilters();
    renderPosts();
  }

  const assistantButton = event.target.closest("[data-assistant-feature]");
  if (assistantButton) {
    activeAssistantFeature = assistantButton.dataset.assistantFeature;
    renderAssistantSwitch();
  }

  const assistantGuideCategoryButton = event.target.closest("[data-assistant-guide-category]");
  if (assistantGuideCategoryButton) {
    activeAssistantGuideCategory = assistantGuideCategoryButton.dataset.assistantGuideCategory;
    assistantGuidePage = 1;
    renderAssistantGuideFeature();
  }

  const assistantGuidePageButton = event.target.closest("[data-assistant-guide-page]");
  if (assistantGuidePageButton) {
    assistantGuidePage = Number(assistantGuidePageButton.dataset.assistantGuidePage);
    renderAssistantGuideFeature();
  }

  const assistantGuideButton = event.target.closest("[data-assistant-guide-id]");
  if (assistantGuideButton) {
    activeAssistantGuideId = Number(assistantGuideButton.dataset.assistantGuideId);
    activeAssistantGuideCategory = assistantGuideDetails.find((guide) => guide.id === activeAssistantGuideId)?.category || activeAssistantGuideCategory;
    assistantGuidePage = 1;
    renderAssistantGuideFeature();
  }

  const boomTagButton = event.target.closest("[data-boom-tag]");
  if (boomTagButton) {
    toggleBoomTag(boomTagButton.dataset.boomTag);
  }

  const inviteFilterButton = event.target.closest("[data-invite-filter]");
  if (inviteFilterButton) {
    activeInviteFilter = inviteFilterButton.dataset.inviteFilter;
    renderInviteFeature();
  }

  if (event.target.closest("#boomClearButton")) {
    selectedBoomTags = [];
    const input = document.querySelector("#boomQuickInput");
    if (input) input.value = "";
    if (activeAssistantFeature === "recruit" && document.querySelector("#tenkaToolContent")) {
      renderTenkaToolContent();
    } else {
      renderBoomFeature();
    }
  }

  if (event.target.closest("#boomCopyButton")) {
    copyBoomResults();
  }
});

document.addEventListener("click", (event) => {
  if (event.target.closest("#tenkaReloadTeams")) {
    resetTenkaTeamList();
  }

  if (event.target.closest("#tenkaLoadMoreTeams")) {
    ensureTenkaTeamList(true);
  }

  if (event.target.closest("#tenkaRunSearch")) {
    resetTenkaSearchResult();
  }

  if (event.target.closest("#tenkaLoadMoreSearch")) {
    ensureTenkaSearchResult(true);
  }

  if (event.target.closest("#tenkaClearSearch")) {
    tenkaSelectedIds = [];
    tenkaBannedIds = [];
    tenkaSearchLeaderId = "all";
    clearTenkaSearchResult();
  }

  if (event.target.closest("#tenkaSearchDetailBack")) {
    tenkaSearchDetailTeamId = null;
    renderTenkaToolContent();
  }

  const detailToolButton = event.target.closest("[data-tenka-search-detail-open]");
  if (detailToolButton) {
    openSearchDetailTeamInTool(detailToolButton.dataset.tenkaSearchDetailOpen);
  }

  const favoriteButton = event.target.closest("[data-tenka-favorite]");
  if (favoriteButton) {
    const id = Number(favoriteButton.dataset.tenkaFavorite);
    if (tenkaFavoriteTeamIds.has(id)) tenkaFavoriteTeamIds.delete(id);
    else tenkaFavoriteTeamIds.add(id);
    renderTenkaToolContent();
  }

  const searchRemove = event.target.closest("[data-tenka-search-remove]");
  if (searchRemove) {
    const id = Number(searchRemove.dataset.tenkaSearchRemove);
    tenkaSelectedIds = tenkaSelectedIds.filter((item) => item !== id);
    tenkaBannedIds = tenkaBannedIds.filter((item) => item !== id);
    if (String(tenkaSearchLeaderId) === String(id)) tenkaSearchLeaderId = "all";
    clearTenkaSearchResult();
  }

  const searchTeamDetail = event.target.closest("[data-tenka-search-team-detail]");
  if (searchTeamDetail && !event.target.closest("button, a, input, select, textarea")) {
    const id = Number(searchTeamDetail.dataset.tenkaSearchTeamDetail);
    const team = findTenkaTeamById(id);
    tenkaSearchDetailTeamId = id;
    tenkaSearchDetailBonds = getDefaultSearchDetailBonds(team);
    renderTenkaToolContent();
  }

  const teamToggle = event.target.closest("[data-tenka-team-toggle]");
  if (teamToggle) {
    const id = Number(teamToggle.dataset.tenkaTeamToggle);
    if (tenkaSelectedIds.includes(id)) {
      tenkaSelectedIds = tenkaSelectedIds.filter((item) => item !== id);
      tenkaBannedIds = [...tenkaBannedIds, id];
    } else if (tenkaBannedIds.includes(id)) {
      tenkaBannedIds = tenkaBannedIds.filter((item) => item !== id);
    } else if (tenkaSelectedIds.length < 5) {
      tenkaSelectedIds = [...tenkaSelectedIds, id];
    }
    if (tenkaSearchLeaderId !== "all" && !tenkaSelectedIds.includes(Number(tenkaSearchLeaderId))) {
      tenkaSearchLeaderId = "all";
    }
    clearTenkaSearchResult();
  }

  const recommendToggle = event.target.closest("[data-tenka-recommend-toggle]");
  if (recommendToggle) {
    const id = Number(recommendToggle.dataset.tenkaRecommendToggle);
    if (!tenkaOwnedIds.includes(id)) {
      tenkaOwnedIds = [...tenkaOwnedIds, id];
      tenkaOwnedBonds[id] = 1;
    } else if ((tenkaOwnedBonds[id] || 1) < 5) {
      tenkaOwnedBonds[id] = (tenkaOwnedBonds[id] || 1) + 1;
    } else {
      delete tenkaOwnedBonds[id];
      tenkaExcludedIds = tenkaExcludedIds.filter((item) => item !== id);
      tenkaRequiredIds = tenkaRequiredIds.filter((item) => item !== id);
      tenkaOwnedIds = tenkaOwnedIds.filter((item) => item !== id);
    }
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }

  const recommendBond = event.target.closest("[data-tenka-recommend-bond]");
  if (recommendBond && !event.target.closest("[data-tenka-recommend-required], [data-tenka-recommend-excluded], [data-tenka-recommend-remove]")) {
    const id = Number(recommendBond.dataset.tenkaRecommendBond);
    if (tenkaOwnedIds.includes(id)) {
      const currentBond = tenkaOwnedBonds[id] || 1;
      tenkaOwnedBonds[id] = currentBond >= 5 ? 1 : currentBond + 1;
      tenkaRecommendResults = [];
      tenkaRecommendStatus = "idle";
      tenkaRecommendMessage = "";
      renderTenkaToolContent();
    }
  }

  const recommendRequired = event.target.closest("[data-tenka-recommend-required]");
  if (recommendRequired) {
    const id = Number(recommendRequired.dataset.tenkaRecommendRequired);
    if (!tenkaOwnedIds.includes(id)) tenkaOwnedIds = [...tenkaOwnedIds, id];
    if (!tenkaOwnedBonds[id]) tenkaOwnedBonds[id] = 1;
    if (tenkaRequiredIds.includes(id)) {
      tenkaRequiredIds = tenkaRequiredIds.filter((item) => item !== id);
    } else {
      tenkaRequiredIds = [...tenkaRequiredIds, id];
      tenkaExcludedIds = tenkaExcludedIds.filter((item) => item !== id);
    }
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }

  const recommendExcluded = event.target.closest("[data-tenka-recommend-excluded]");
  if (recommendExcluded) {
    const id = Number(recommendExcluded.dataset.tenkaRecommendExcluded);
    if (tenkaExcludedIds.includes(id)) {
      tenkaExcludedIds = tenkaExcludedIds.filter((item) => item !== id);
    } else {
      tenkaExcludedIds = [...tenkaExcludedIds, id];
      tenkaRequiredIds = tenkaRequiredIds.filter((item) => item !== id);
    }
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }

  const recommendRemove = event.target.closest("[data-tenka-recommend-remove]");
  if (recommendRemove) {
    const id = Number(recommendRemove.dataset.tenkaRecommendRemove);
    delete tenkaOwnedBonds[id];
    tenkaOwnedIds = tenkaOwnedIds.filter((item) => item !== id);
    tenkaRequiredIds = tenkaRequiredIds.filter((item) => item !== id);
    tenkaExcludedIds = tenkaExcludedIds.filter((item) => item !== id);
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }

  const registerRemove = event.target.closest("[data-tenka-register-remove]");
  if (registerRemove) {
    const id = Number(registerRemove.dataset.tenkaRegisterRemove);
    tenkaRegisterStatus = "idle";
    tenkaRegisterMessage = "";
    tenkaRegisterIds = tenkaRegisterIds.filter((item) => item !== id);
    renderTenkaToolContent();
  }

  const registerToggle = event.target.closest("[data-tenka-register-toggle]");
  if (registerToggle) {
    const id = Number(registerToggle.dataset.tenkaRegisterToggle);
    tenkaRegisterStatus = "idle";
    tenkaRegisterMessage = "";
    if (tenkaRegisterIds.includes(id)) {
      tenkaRegisterIds = tenkaRegisterIds.filter((item) => item !== id);
    } else if (tenkaRegisterIds.length < 5) {
      tenkaRegisterIds = [...tenkaRegisterIds, id];
    }
    renderTenkaToolContent();
  }

  const simToggle = event.target.closest("[data-tenka-sim-toggle]");
  if (simToggle) {
    const id = Number(simToggle.dataset.tenkaSimToggle);
    if (tenkaSimulatorIds.includes(id)) {
      const removeIndex = tenkaSimulatorIds.indexOf(id);
      tenkaSimulatorIds = tenkaSimulatorIds.filter((item) => item !== id);
      if (removeIndex >= 0) tenkaSimulatorBonds.splice(removeIndex, 1);
    } else if (tenkaSimulatorIds.length < 5) {
      tenkaSimulatorIds = [...tenkaSimulatorIds, id];
      tenkaSimulatorBonds[tenkaSimulatorIds.length - 1] = 5;
    }
    syncTenkaSimulatorBonds();
    tenkaSimulatorStarted = false;
    tenkaSimulatorFrameReady = false;
    tenkaSimulatorEngineSrc = "";
    renderTenkaToolContent();
  }

  const simRemove = event.target.closest("[data-tenka-sim-remove]");
  if (simRemove) {
    const id = Number(simRemove.dataset.tenkaSimRemove);
    const removeIndex = tenkaSimulatorIds.indexOf(id);
    tenkaSimulatorIds = tenkaSimulatorIds.filter((item) => item !== id);
    if (removeIndex >= 0) tenkaSimulatorBonds.splice(removeIndex, 1);
    syncTenkaSimulatorBonds();
    tenkaSimulatorStarted = false;
    tenkaSimulatorFrameReady = false;
    tenkaSimulatorEngineSrc = "";
    renderTenkaToolContent();
  }

  const simCycleBond = event.target.closest("[data-tenka-sim-cycle-bond]");
  if (simCycleBond && !event.target.closest("button, a, input, select, textarea")) {
    const index = Number(simCycleBond.dataset.tenkaSimCycleBond);
    tenkaSimulatorBonds[index] = (Number(tenkaSimulatorBonds[index]) || 1) >= 5 ? 1 : Number(tenkaSimulatorBonds[index]) + 1;
    if (tenkaSimulatorStarted && tenkaSimulatorIds.length === 5) {
      tenkaSimulatorFrameReady = false;
      tenkaSimulatorEngineSrc = buildTenkaSimulatorUrl();
    }
    renderTenkaToolContent();
  }

  const labToggle = event.target.closest("[data-tenka-lab-toggle]");
  if (labToggle) {
    const id = Number(labToggle.dataset.tenkaLabToggle);
    resetTenkaLabSource();
    tenkaLabStarted = false;
    if (tenkaLabIds.includes(id)) {
      const removeIndex = tenkaLabIds.indexOf(id);
      tenkaLabIds = tenkaLabIds.filter((item) => item !== id);
      tenkaLabBonds.splice(removeIndex, 1);
      while (tenkaLabBonds.length < 5) tenkaLabBonds.push(5);
    } else if (tenkaLabIds.length < 5) {
      tenkaLabIds = [...tenkaLabIds, id];
    }
    renderTenkaToolContent();
  }

  const labRemove = event.target.closest("[data-tenka-lab-remove]");
  if (labRemove) {
    const id = Number(labRemove.dataset.tenkaLabRemove);
    const removeIndex = tenkaLabIds.indexOf(id);
    resetTenkaLabSource();
    tenkaLabIds = tenkaLabIds.filter((item) => item !== id);
    if (removeIndex >= 0) tenkaLabBonds.splice(removeIndex, 1);
    while (tenkaLabBonds.length < 5) tenkaLabBonds.push(5);
    if (tenkaLabIds.length < 5) tenkaLabStarted = false;
    renderTenkaToolContent();
  }

  const labCycleBond = event.target.closest("[data-tenka-lab-cycle-bond]");
  if (labCycleBond && !event.target.closest("button, a, input, select, textarea")) {
    const index = Number(labCycleBond.dataset.tenkaLabCycleBond);
    tenkaLabBonds[index] = (Number(tenkaLabBonds[index]) || 1) >= 5 ? 1 : Number(tenkaLabBonds[index]) + 1;
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaClearRecommend")) {
    tenkaOwnedIds = [];
    tenkaRequiredIds = [];
    tenkaExcludedIds = [];
    tenkaOwnedBonds = {};
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    tenkaRecommendProgress = 0;
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaRunRecommend")) {
    runTenkaRecommendation();
  }

  if (event.target.closest("#tenkaSubmitRegister")) {
    submitTenkaRegisterDeck();
  }

  if (event.target.closest("#tenkaCopyRegister")) {
    copyTextToClipboard(tenkaRegisterIds.join(" "));
  }

  if (event.target.closest("#tenkaClearRegister")) {
    tenkaRegisterIds = [];
    tenkaRegisterStatus = "idle";
    tenkaRegisterMessage = "";
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaStartSim")) {
    if (tenkaSimulatorIds.length === 5) {
      syncTenkaSimulatorBonds();
      tenkaSimulatorStarted = true;
      tenkaSimulatorFrameReady = false;
      tenkaSimulatorEngineSrc = buildTenkaSimulatorUrl();
      renderTenkaToolContent();
      return;
    }
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaStartLab")) {
    if (tenkaLabIds.length === 5) {
      tenkaLabStarted = true;
    }
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaLabAllBondOne")) {
    tenkaLabBonds = [1, 1, 1, 1, 1];
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaLabBackSelect")) {
    tenkaLabStarted = false;
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaLabOpenSimulator")) {
    if (tenkaLabIds.length === 5) {
      tenkaSimulatorIds = [...tenkaLabIds];
      tenkaSimulatorBonds = tenkaLabBonds.slice(0, 5);
      tenkaSimulatorStarted = true;
      tenkaSimulatorFrameReady = false;
      tenkaSimulatorEngineSrc = buildTenkaLabSimulatorUrl();
      activeAssistantFeature = "simulator";
      renderAssistantSwitch();
      return;
    }
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaResetLab")) {
    tenkaLabStarted = false;
    tenkaLabIds = [];
    tenkaLabBonds = [5, 5, 5, 5, 5];
    resetTenkaLabSource();
    tenkaLabBossPreset = "dummyPlus";
    tenkaLabBossHp = 10854389981;
    tenkaLabBossElement = -1;
    tenkaLabHitAll = true;
    tenkaLabDamageReductions = [0, 0, 0, 0, 0];
    tenkaLabSpecialBoss = "0";
    renderTenkaToolContent();
  }

  if (event.target.closest("#tenkaResetSim")) {
    tenkaSimulatorStarted = false;
    tenkaSimulatorFrameReady = false;
    tenkaSimulatorEngineSrc = "";
    tenkaSimulatorIds = [];
    tenkaSimulatorBonds = [5, 5, 5, 5, 5];
    renderTenkaToolContent();
  }

});

document.addEventListener("dragstart", (event) => {
  const labSlot = event.target.closest("[data-tenka-lab-selected-id]");
  if (!labSlot) return;
  tenkaLabDragId = Number(labSlot.dataset.tenkaLabSelectedId);
  event.dataTransfer?.setData("text/plain", String(tenkaLabDragId));
});

document.addEventListener("dragover", (event) => {
  if (event.target.closest("[data-tenka-lab-selected-id]")) {
    event.preventDefault();
  }
});

document.addEventListener("drop", (event) => {
  const targetSlot = event.target.closest("[data-tenka-lab-selected-id]");
  if (!targetSlot || !tenkaLabDragId) return;
  event.preventDefault();
  const targetId = Number(targetSlot.dataset.tenkaLabSelectedId);
  const fromIndex = tenkaLabIds.indexOf(tenkaLabDragId);
  const toIndex = tenkaLabIds.indexOf(targetId);
  if (fromIndex < 0 || toIndex < 0 || fromIndex === toIndex) return;
  const [movedId] = tenkaLabIds.splice(fromIndex, 1);
  const [movedBond] = tenkaLabBonds.splice(fromIndex, 1);
  tenkaLabIds.splice(toIndex, 0, movedId);
  tenkaLabBonds.splice(toIndex, 0, movedBond);
  tenkaLabDragId = null;
  resetTenkaLabSource();
  renderTenkaToolContent();
});

document.addEventListener("dragend", () => {
  tenkaLabDragId = null;
});

document.addEventListener("input", (event) => {
  if (event.target.matches("#tenkaKeywordInput")) {
    tenkaSearchKeyword = event.target.value;
    if (activeAssistantFeature === "search") {
      tenkaSearchHasRun = false;
      tenkaSearchDetailTeamId = null;
      tenkaSearchResults = [];
      tenkaSearchPage = 0;
      tenkaSearchTotalCount = 0;
      tenkaDataStatus.search = "idle";
      refreshTenkaSearchPickerOnly();
    } else {
      renderTenkaToolContent();
    }
  }
  if (event.target.matches("#tenkaRecommendFit")) {
    tenkaRecommendFitText = event.target.value.trim();
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }
  if (event.target.matches("#boomQuickInput")) {
    applyBoomQuickInput();
  }
});

document.addEventListener("change", (event) => {
  if (event.target.matches("#tenkaRaritySelect")) {
    tenkaSearchRarity = event.target.value;
    if (activeAssistantFeature === "search") clearTenkaSearchResult();
    else renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaElementSelect")) {
    tenkaSearchElement = event.target.value;
    if (activeAssistantFeature === "search") clearTenkaSearchResult();
    else renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaRoleSelect")) {
    tenkaSearchRole = event.target.value;
    if (activeAssistantFeature === "search") clearTenkaSearchResult();
    else renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaDeckCount")) {
    tenkaDeckCount = Number(event.target.value);
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaRecommendHpUp")) {
    tenkaRecommendHpUp = Number(event.target.value);
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaRecommendBossElement")) {
    tenkaRecommendBossElement = event.target.value;
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaRecommendHitAll")) {
    tenkaRecommendHitAll = event.target.checked;
    tenkaRecommendResults = [];
    tenkaRecommendStatus = "idle";
    tenkaRecommendMessage = "";
    renderTenkaToolContent();
  }
  if (event.target.matches("[data-tenka-sim-bond]")) {
    tenkaSimulatorBonds[Number(event.target.dataset.tenkaSimBond)] = Number(event.target.value);
    tenkaSimulatorStarted = false;
    renderTenkaToolContent();
  }
  if (event.target.matches("[data-tenka-search-detail-bond]")) {
    tenkaSearchDetailBonds[Number(event.target.dataset.tenkaSearchDetailBond)] = Number(event.target.value);
    renderTenkaToolContent();
  }
  if (event.target.matches("[data-tenka-lab-bond]")) {
    tenkaLabBonds[Number(event.target.dataset.tenkaLabBond)] = Number(event.target.value);
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaLabBossPreset")) {
    tenkaLabBossPreset = event.target.value;
    const preset = tenkaLabBossPresets.find(([key]) => key === tenkaLabBossPreset);
    if (preset?.[2]) tenkaLabBossHp = preset[2];
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaLabBossHp")) {
    tenkaLabBossHp = Math.max(1, Math.floor(Number(event.target.value) || 10854389981));
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaLabBossElement")) {
    tenkaLabBossElement = Number(event.target.value);
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaLabHitAll")) {
    tenkaLabHitAll = event.target.checked;
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaLabSpecialBoss")) {
    tenkaLabSpecialBoss = event.target.value;
    renderTenkaToolContent();
  }
  if (event.target.matches("[data-tenka-lab-option]")) {
    const index = Number(event.target.dataset.tenkaLabOption);
    tenkaLabDamageReductions[index] = clampLabPercent(event.target.value);
    renderTenkaToolContent();
  }
  if (event.target.matches("#tenkaTeamSort")) {
    tenkaTeamSort = Number(event.target.value);
    resetTenkaTeamList();
  }
  if (event.target.matches("#tenkaSearchSort")) {
    tenkaSearchSort = Number(event.target.value);
    clearTenkaSearchResult();
  }
  if (event.target.matches("#tenkaSearchLeaderSelect")) {
    tenkaSearchLeaderId = event.target.value;
    clearTenkaSearchResult();
  }
});

document.querySelector("#searchInput").addEventListener("input", () => {
  renderGuides();
  renderPosts();
});

document.querySelector("#inviteInput")?.addEventListener("input", updateInviteResult);
document.querySelector("#boomQuickInput")?.addEventListener("input", applyBoomQuickInput);

renderGuideFilters();
renderPostFilters();
renderGuides();
renderPosts();
renderProfile();
applyInitialRoute();
