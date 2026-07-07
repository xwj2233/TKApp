package com.fusheng.community.data.repository

import com.fusheng.community.data.model.AssistantToolRole
import com.fusheng.community.data.model.AssistantToolSimulation
import com.fusheng.community.data.model.AssistantToolTeam
import com.fusheng.community.data.model.AssistantToolTeamMember
import com.fusheng.community.data.model.FavoriteItem
import com.fusheng.community.data.model.GameCharacter
import com.fusheng.community.data.model.Guide
import com.fusheng.community.data.model.InviteCode
import com.fusheng.community.data.model.MessageItem
import com.fusheng.community.data.model.Post
import com.fusheng.community.data.model.RecruitCandidate
import com.fusheng.community.data.model.RecruitFilterGroup
import com.fusheng.community.data.model.RecruitRecord
import com.fusheng.community.data.model.RecruitRateResult
import com.fusheng.community.data.model.ReportRecord
import com.fusheng.community.data.model.UserProfile
import com.fusheng.community.data.model.VisitorEntry
import com.fusheng.community.data.model.VisitorLoginPage
import java.util.Locale

class FakeCommunityRepository : CommunityRepository {
    override fun postCategories(): List<String> = listOf("阵容搭配", "活动情报", "招募记录", "攻略心得", "问题求助")

    override fun posts(): List<Post> = listOf(
        Post("p1", "浮生小队长", "新版本开荒阵容怎么搭？", "整理了三套低成本阵容，适合刚回坑的玩家。", "阵容搭配", 236, 42, true),
        Post("p2", "云上攻略组", "全域招募审核通过记录", "这次招募更适合缺少治疗位的队伍，建议先看角色定位。", "招募记录", 128, 18),
        Post("p3", "晴川", "活动兑换优先级讨论", "体力有限时优先兑换突破材料，其次是技能书。", "活动情报", 98, 25)
    )

    override fun reports(): List<ReportRecord> = listOf(
        ReportRecord("r1", "帖子：重复刷屏招募", "重复内容", "已处理"),
        ReportRecord("r2", "评论：无关广告", "广告内容", "审核中")
    )
}

class FakeGuideRepository : GuideRepository {
    override fun guides(): List<Guide> = listOf(
        Guide(
            "g1",
            "布魔开荒路线总览",
            "从主线推进、每日体力、角色练度三个维度整理前期路线，避免资源分散。",
            "新手指南",
            "V2.4",
            "访客攻略",
            listOf("开荒", "资源"),
            "2026-05-30",
            true,
            listOf(
                "前期优先保证主线推进和基础队伍成型，体力集中投入可稳定提升战力的材料本。",
                "角色养成先确定一队核心输出，再补齐治疗、守护和辅助位，避免同时拉满过多角色。",
                "遇到卡关时先检查等级、潜力、装备和队伍定位，再考虑更换阵容。"
            )
        ),
        Guide(
            "g2",
            "每日资源规划",
            "按收益优先级整理每日必做内容，适合访客快速确认今天该刷什么。",
            "资源规划",
            "V2.4",
            "访客攻略",
            listOf("日常", "体力"),
            "2026-05-30",
            true,
            listOf(
                "每日资源先完成限时任务和高价值副本，再处理常规材料补缺。",
                "体力不足时优先刷当前主力角色的突破与技能材料，通用材料放在次级顺位。",
                "活动期根据兑换商店价值调整体力分配，避免活动结束前留下关键奖励。"
            )
        ),
        Guide(
            "g3",
            "队伍构筑基础",
            "用输出、治疗、守护、辅助、妨碍五类定位拆解通用配队思路。",
            "阵容配队",
            "V2.4",
            "访客攻略",
            listOf("阵容", "定位"),
            "2026-05-30",
            true,
            listOf(
                "稳定队伍通常需要明确的主输出和保护链，辅助位用于放大伤害或补足循环。",
                "高压关卡优先考虑生存与解控，低压刷本再追求极限输出效率。",
                "同一角色在不同关卡里的价值会变化，配队时要看敌方机制而不是只看稀有度。"
            )
        ),
        Guide(
            "g4",
            "属性克制与关卡判断",
            "进入关卡前先判断敌方属性、攻击节奏和控制方式，再决定队伍调整。",
            "关卡攻略",
            "V2.4",
            "访客攻略",
            listOf("属性", "机制"),
            "2026-05-30",
            false,
            listOf(
                "属性克制可以降低练度压力，但机制关更需要针对敌方行动模式做应对。",
                "如果敌方爆发集中在固定回合，应提前安排防御、护盾或治疗窗口。",
                "多段伤害和持续伤害关卡通常更考验续航，单次高伤关卡更考验减伤与护盾。"
            )
        ),
        Guide(
            "g5",
            "角色养成优先级",
            "按照主力、泛用、对策三个层级安排培养顺序，降低材料浪费。",
            "角色养成",
            "V2.4",
            "访客攻略",
            listOf("养成", "技能"),
            "2026-05-30",
            false,
            listOf(
                "主力输出的等级和关键技能优先级最高，其次是能长期进入多套阵容的泛用辅助。",
                "对策角色不一定要满练，达到机制门槛后即可暂停投入。",
                "培养前先确认角色在当前账号中的职责，避免重复建设同定位角色。"
            )
        )
    )

    override fun characters(): List<GameCharacter> = listOf(
        GameCharacter("c1", "青岚", "辅助", "SSR", "风", "提供团队增益和行动条推进。"),
        GameCharacter("c2", "墨羽", "输出", "SSR", "暗", "擅长爆发收割，适合速攻阵容。"),
        GameCharacter("c3", "白芷", "治疗", "SR", "水", "稳定回复与净化，开荒容错高。"),
        GameCharacter("c4", "赤霄", "坦克", "SSR", "火", "承伤能力强，可保护后排核心。")
    )
}

class FakeAssistantRepository : AssistantRepository {
    override fun recruitRecords(): List<RecruitRecord> = listOf(
        RecruitRecord("a1", "治疗位全域招募", "审核中", 65, "已提交角色截图，等待社区审核。"),
        RecruitRecord("a2", "速攻队补强计划", "已通过", 100, "推荐墨羽与青岚组合。"),
        RecruitRecord("a3", "活动小队招募", "需补充", 35, "缺少队伍截图，请补充图片。")
    )

    override fun inviteCodes(): List<InviteCode> = listOf(
        InviteCode("NNIH3O", false, "访客只读邀请码"),
        InviteCode("VGVM4L", false, "访客只读邀请码"),
        InviteCode("29MOWU", false, "访客只读邀请码"),
        InviteCode("B34LVQ", true, "已完成记录"),
        InviteCode("00LYGB", false, "访客只读邀请码"),
        InviteCode("Y5ET6J", false, "访客只读邀请码")
    )

    override fun recruitCandidates(): List<RecruitCandidate> = listOf(
        RecruitCandidate("10001", "巴尔", "SSR", listOf("火属性", "攻击者", "魔族", "中体型", "美乳", "领袖", "输出", "爆发力"), "100%"),
        RecruitCandidate("10002", "撒旦", "SSR", listOf("暗属性", "守护者", "魔族", "中体型", "巨乳", "领袖", "防御", "生存力", "回击"), "100%"),
        RecruitCandidate("10003", "伊布力斯", "SSR", listOf("光属性", "攻击者", "魔族", "中体型", "美乳", "领袖", "输出", "群体攻击"), "100%"),
        RecruitCandidate("10004", "萨露西亚", "SSR", listOf("风属性", "辅助者", "亚人", "中体型", "巨乳", "领袖", "支援", "爆发力"), "100%"),
        RecruitCandidate("10010", "蕾欧娜", "SR", listOf("水属性", "守护者", "人类", "中体型", "美乳", "菁英", "保护", "防御", "生存力"), "33%"),
        RecruitCandidate("10011", "菲欧拉", "SR", listOf("光属性", "治疗者", "人类", "中体型", "美乳", "菁英", "回复"), "25%"),
        RecruitCandidate("10012", "律木", "SR", listOf("风属性", "攻击者", "人类", "中体型", "美乳", "菁英", "输出", "群体攻击"), "25%")
    )

    override fun roles(): List<AssistantToolRole> = listOf(
        AssistantToolRole("10001", "巴尔", "SSR", "火属性", "攻击者", "/images/characters/cs10001_0_0.webp"),
        AssistantToolRole("10003", "伊布力斯", "SSR", "光属性", "攻击者", "/images/characters/cs10003_0_0.webp"),
        AssistantToolRole("10004", "赛露西亚", "SSR", "风属性", "辅助者", "/images/characters/cs10004_0_0.webp"),
        AssistantToolRole("10005", "兰儿", "SSR", "水属性", "攻击者", "/images/characters/cs10005_0_0.webp"),
        AssistantToolRole("10006", "露露", "SSR", "风属性", "治疗者", "/images/characters/cs10006_0_0.webp")
    )

    override fun teams(limit: Int): List<AssistantToolTeam> = listOf(
        AssistantToolTeam(
            id = "local-1",
            rank = 1,
            name = "本地队伍",
            damage = "299.03亿",
            damageValue = 29903000000L,
            rounds = "13",
            members = roles().take(5).map { AssistantToolTeamMember(it, 5) },
            actionRows = listOf("1回合：1攻 > 2攻 > 3攻 > 4攻 > 5攻")
        )
    ).take(limit)

    override fun searchTeams(selectedIds: List<String>, bannedIds: List<String>, limit: Int): List<AssistantToolTeam> =
        teams(limit).filter { team ->
            selectedIds.all { id -> team.members.any { it.role.id == id } } &&
                bannedIds.none { id -> team.members.any { it.role.id == id } }
        }.ifEmpty { teams(1) }

    override fun recommendTeams(
        ownedIds: List<String>,
        requiredIds: List<String>,
        excludedIds: List<String>,
        bonds: Map<String, Int>,
        limit: Int
    ): List<AssistantToolTeam> = searchTeams(requiredIds.ifEmpty { ownedIds.take(1) }, excludedIds, limit)

    override fun simulateTeam(ids: List<String>, bonds: Map<String, Int>, teamId: String?): AssistantToolSimulation =
        AssistantToolSimulation(
            damage = "299.03亿",
            damageValue = 29903000000L,
            bossHpText = "108.54亿",
            currentTurn = 1,
            rounds = "13",
            actionRows = listOf("1回合：1攻 > 2攻 > 3攻 > 4攻 > 5攻"),
            engine = "fake-local"
        )
}

class FakeVisitorRepository(
    private val guideRepository: GuideRepository = FakeGuideRepository(),
    private val assistantRepository: AssistantRepository = FakeAssistantRepository()
) : VisitorRepository {
    private val inviteCodePattern = Regex("^(?=.*[A-Z])[A-Z0-9]{6}$")
    private val recruitPool = listOf(
        RecruitPoolEntry(10001, "바알", "SSR", "화속성 딜러 마족 표준체형 리더 데미지"),
        RecruitPoolEntry(10002, "사탄", "SSR", "암속성 탱커 마족 표준체형 거유 리더 방어 생존력 반격"),
        RecruitPoolEntry(10003, "이블리스", "SSR", "광속성 딜러 마족 표준체형 리더 데미지 생존력 범위공격"),
        RecruitPoolEntry(10004, "살루시아", "SSR", "풍속성 서포터 야인 표준체형 거유 리더 지원 폭발력"),
        RecruitPoolEntry(10005, "란", "SSR", "수속성 딜러 야인 작은체형 빈유 리더 데미지 폭발력 전투"),
        RecruitPoolEntry(10006, "루루", "SSR", "풍속성 힐러 인간 리더 회복"),
        RecruitPoolEntry(10007, "밀레", "SSR", "광속성 딜러 표준체형 리더 지원"),
        RecruitPoolEntry(10008, "KS-Ⅷ", "SSR", "암속성 딜러 표준체형 리더 데미지 폭발력 전투"),
        RecruitPoolEntry(10018, "울타", "SSR", "풍속성 탱커 인간 표준체형 리더 보호 방어 생존력"),
        RecruitPoolEntry(10019, "아야네", "SSR", "광속성 딜러 인간 표준체형 리더 폭발력 데미지"),
        RecruitPoolEntry(10020, "무엘라", "SSR", "풍속성 디스럽터 인간 표준체형 리더 지원 쇠약"),
        RecruitPoolEntry(10021, "하쿠", "SSR", "풍속성 힐러 야인 리더 회복 지원"),
        RecruitPoolEntry(10028, "치즈루", "SSR", "풍속성 딜러 마족 표준체형 리더 데미지 폭발력"),
        RecruitPoolEntry(10033, "아르티아", "SSR", "암속성 디스럽터 야인 빈유 리더 쇠약"),
        RecruitPoolEntry(10037, "메스미나", "SSR", "화속성 디스럽터 마족 빈유 리더 쇠약"),
        RecruitPoolEntry(10039, "라티아", "SSR", "암속성 딜러 마족 표준체형 거유 리더 데미지 폭발력"),
        RecruitPoolEntry(10045, "슈텐", "SSR", "화속성 딜러 야인 표준체형 빈유 리더 데미지"),
        RecruitPoolEntry(10047, "테키", "SSR", "풍속성 딜러 인간 표준체형 리더 데미지 쇠약"),
        RecruitPoolEntry(10048, "모모", "SSR", "수속성 딜러 마족 빈유 리더 데미지 폭발력"),
        RecruitPoolEntry(10049, "파야", "SSR", "화속성 힐러 마족 리더 회복 지원"),
        RecruitPoolEntry(10056, "카시피나", "SSR", "수속성 탱커 야인 표준체형 거유 리더 보호 방어 반격"),
        RecruitPoolEntry(10057, "에피나", "SSR", "암속성 서포터 인간 표준체형 빈유 리더 지원"),
        RecruitPoolEntry(10059, "이노리", "SSR", "풍속성 딜러 야인 표준체형 리더 데미지"),
        RecruitPoolEntry(10062, "세라프", "SSR", "수속성 힐러 야인 표준체형 리더 보호 회복 지원"),
        RecruitPoolEntry(10063, "에밀리", "SSR", "광속성 서포터 인간 표준체형 거유 리더 회복 지원"),
        RecruitPoolEntry(10066, "안젤리카", "SSR", "암속성 딜러 리더 데미지 폭발력 전투"),
        RecruitPoolEntry(10068, "렌", "SSR", "화속성 힐러 인간 표준체형 리더 회복 보호 지원"),
        RecruitPoolEntry(10084, "미루", "SSR", "화속성 딜러 리더 폭발력 생존력"),
        RecruitPoolEntry(10009, "아이카", "SR", "암속성 서포터 마족 표준체형 미유 정예 지원"),
        RecruitPoolEntry(10010, "레오나", "SR", "수속성 탱커 인간 표준체형 미유 정예 보호 방어 생존력"),
        RecruitPoolEntry(10011, "피오라", "SR", "광속성 힐러 인간 표준체형 미유 정예 회복"),
        RecruitPoolEntry(10012, "리츠키", "SR", "풍속성 딜러 인간 표준체형 미유 정예 데미지 폭발력 범위공격"),
        RecruitPoolEntry(10013, "미나요미", "SR", "화속성 딜러 야인 표준체형 미유 정예 쇠약 전투"),
        RecruitPoolEntry(10014, "시즈카", "SR", "수속성 디스럽터 야인 작은체형 미유 정예 방해 쇠약"),
        RecruitPoolEntry(10015, "쥬노안", "SR", "암속성 딜러 인간 표준체형 거유 정예 데미지 지원"),
        RecruitPoolEntry(10016, "브리트니", "SR", "광속성 디스럽터 인간 미유 정예 지원 쇠약 폭발력 범위공격"),
        RecruitPoolEntry(10036, "나프라라", "SR", "풍속성 탱커 마족 표준체형 거유 정예 보호 방어 회복 생존력"),
        RecruitPoolEntry(10038, "토타라", "SR", "광속성 딜러 인간 표준체형 미유 정예 데미지 쇠약 폭발력"),
        RecruitPoolEntry(10041, "호타루", "SR", "수속성 힐러 인간 표준체형 빈유 정예 회복 지원"),
        RecruitPoolEntry(10046, "가벨", "SR", "풍속성 딜러 인간 표준체형 미유 정예 데미지"),
        RecruitPoolEntry(10051, "프리실라", "SR", "암속성 디스럽터 야인 미유 정예 쇠약"),
        RecruitPoolEntry(10055, "타노시아", "SR", "광속성 서포터 야인 미유 정예 회복"),
        RecruitPoolEntry(10801, "아이린", "R", "광속성 힐러 인간 표준체형 거유 회복"),
        RecruitPoolEntry(10802, "나나", "R", "풍속성 딜러 마족 작은체형 빈유 데미지"),
        RecruitPoolEntry(10803, "아이리스", "R", "화속성 딜러 야인 작은체형 빈유 데미지 전투 범위공격"),
        RecruitPoolEntry(10804, "도라", "R", "풍속성 탱커 야인 표준체형 미유 보호 방어 생존력"),
        RecruitPoolEntry(10805, "세바스", "R", "암속성 디스럽터 마족 표준체형 미유 방해"),
        RecruitPoolEntry(10806, "마를렌", "R", "수속성 힐러 야인 표준체형 미유 회복"),
        RecruitPoolEntry(10807, "유이", "R", "화속성 딜러 인간 작은체형 거유 데미지 전투"),
        RecruitPoolEntry(10808, "소라카", "R", "암속성 디스럽터 야인 표준체형 미유 쇠약"),
        RecruitPoolEntry(10813, "이아", "R", "광속성 힐러 인간 작은체형 빈유 회복"),
        RecruitPoolEntry(10901, "사이렌", "N", "암속성 탱커 인간 표준체형 미유 병사 보호 방어"),
        RecruitPoolEntry(10902, "페트라", "N", "광속성 딜러 인간 표준체형 빈유 병사 데미지 범위공격"),
        RecruitPoolEntry(10903, "프레이", "N", "광속성 탱커 마족 표준체형 미유 병사 보호 방어"),
        RecruitPoolEntry(10904, "마누엘라", "N", "암속성 딜러 마족 표준체형 미유 병사 데미지"),
        RecruitPoolEntry(10905, "키쿄", "N", "화속성 디스럽터 인간 표준체형 미유 병사 쇠약"),
        RecruitPoolEntry(10906, "카에데", "N", "풍속성 힐러 인간 표준체형 미유 병사 회복"),
        RecruitPoolEntry(10907, "올라", "N", "풍속성 딜러 야인 표준체형 미유 병사 데미지"),
        RecruitPoolEntry(10908, "콜레트", "N", "수속성 딜러 야인 작은체형 빈유 병사 데미지 폭발력"),
        RecruitPoolEntry(10909, "샤린", "N", "화속성 탱커 인간 표준체형 미유 병사 보호 방어 범위공격"),
        RecruitPoolEntry(10910, "마티나", "N", "광속성 탱커 인간 표준체형 미유 병사 보호 방어 생존력"),
        RecruitPoolEntry(10911, "클레어", "N", "광속성 힐러 인간 표준체형 미유 병사 회복"),
        RecruitPoolEntry(10912, "로라", "N", "수속성 디스럽터 마족 작은체형 미유 병사 회복 쇠약 생존력"),
        RecruitPoolEntry(10913, "미르노", "N", "풍속성 탱커 야인 표준체형 거유 병사 보호 방어 방해"),
        RecruitPoolEntry(10914, "라미아", "N", "화속성 디스럽터 마족 표준체형 미유 병사 방해 쇠약"),
        RecruitPoolEntry(10915, "하피", "N", "풍속성 디스럽터 마족 표준체형 미유 병사 방해 쇠약"),
        RecruitPoolEntry(10916, "안나", "N", "화속성 탱커 인간 표준체형 미유 병사 보호 방어"),
        RecruitPoolEntry(10917, "브란", "N", "풍속성 딜러 인간 표준체형 미유 병사 데미지 방어"),
        RecruitPoolEntry(10918, "노노카", "N", "수속성 딜러 인간 표준체형 미유 병사 데미지 폭발력"),
        RecruitPoolEntry(10919, "징벌천사", "N", "수속성 탱커 병사 생존력"),
        RecruitPoolEntry(10920, "복음천사", "N", "수속성 힐러 병사"),
        RecruitPoolEntry(10921, "몰리", "N", "인간 수속성 빈유 딜러 작은체형 병사 데미지"),
        RecruitPoolEntry(10922, "3호", "N", "광속성 딜러 작은체형 미유 병사 데미지 생존력"),
        RecruitPoolEntry(10923, "세실", "N", "풍속성 딜러 야인 표준체형 거유 병사 데미지 폭발력"),
        RecruitPoolEntry(10924, "무무", "N", "암속성 디스럽터 표준체형 미유 병사 보호 방해 생존력"),
        RecruitPoolEntry(10933, "안야", "N", "인간 풍속성 디스럽터 병사")
    )

    private val quickTagMap = mapOf(
        '火' to "火属性",
        '水' to "水属性",
        '风' to "风属性",
        '光' to "光属性",
        '暗' to "暗属性",
        '攻' to "攻击者",
        '输' to "输出",
        '治' to "治疗者",
        '守' to "守护者",
        '坦' to "守护者",
        '辅' to "辅助者",
        '妨' to "妨碍者",
        '干' to "干扰",
        '人' to "人类",
        '魔' to "魔族",
        '亚' to "亚人",
        '小' to "小体型",
        '中' to "中体型",
        '贫' to "贫乳",
        '美' to "美乳",
        '巨' to "巨乳",
        '领' to "领袖",
        '菁' to "菁英",
        '防' to "防御",
        '削' to "削弱",
        '护' to "保护",
        '复' to "回复",
        '支' to "支援",
        '爆' to "爆发力",
        '生' to "生存力",
        '越' to "越战越强",
        '群' to "群体攻击",
        '击' to "回击"
    )

    private val recruitTagOrder = listOf(
        "火属性", "水属性", "风属性", "光属性", "暗属性",
        "攻击者", "治疗者", "守护者", "辅助者", "妨碍者",
        "人类", "魔族", "亚人",
        "小体型", "中体型",
        "贫乳", "美乳", "巨乳",
        "士兵", "菁英", "领袖",
        "防御", "干扰", "输出", "保护", "回复", "支援", "削弱",
        "爆发力", "生存力", "越战越强", "群体攻击", "回击"
    )

    private val recruitTagToSource = mapOf(
        "火属性" to "화속성",
        "水属性" to "수속성",
        "风属性" to "풍속성",
        "光属性" to "광속성",
        "暗属性" to "암속성",
        "攻击者" to "딜러",
        "治疗者" to "힐러",
        "守护者" to "탱커",
        "辅助者" to "서포터",
        "妨碍者" to "디스럽터",
        "人类" to "인간",
        "魔族" to "마족",
        "亚人" to "야인",
        "小体型" to "작은체형",
        "中体型" to "표준체형",
        "贫乳" to "빈유",
        "美乳" to "미유",
        "巨乳" to "거유",
        "士兵" to "병사",
        "菁英" to "정예",
        "领袖" to "리더",
        "防御" to "방어",
        "干扰" to "방해",
        "输出" to "데미지",
        "保护" to "보호",
        "回复" to "회복",
        "支援" to "지원",
        "削弱" to "쇠약",
        "爆发力" to "폭발력",
        "生存力" to "생존력",
        "越战越强" to "전투",
        "群体攻击" to "범위공격",
        "回击" to "반격"
    )

    private val sourceTagToRecruit = recruitTagToSource.entries.associate { it.value to it.key }

    private val recruitNameById = mapOf(
        10001 to "巴尔",
        10002 to "撒旦",
        10003 to "伊布力斯",
        10004 to "赛露西亚",
        10005 to "兰儿",
        10006 to "露露",
        10007 to "圣米勒",
        10008 to "KS-Ⅷ",
        10018 to "古勇",
        10019 to "现勇",
        10020 to "未勇",
        10021 to "贤者",
        10028 to "千鹤",
        10033 to "睡萝",
        10037 to "蛇后",
        10039 to "血族",
        10045 to "伊吹",
        10047 to "狄",
        10048 to "莫默",
        10049 to "法雅",
        10056 to "堕龙",
        10057 to "煌星",
        10059 to "马娘",
        10062 to "商狐",
        10063 to "大女仆",
        10066 to "千咒",
        10068 to "莲",
        10084 to "咪噜"
    )

    override fun loginPage(): VisitorLoginPage = VisitorLoginPage(
        websiteName = "浮生社区",
        content = "访客模式可查看邀请码、攻略内容与布魔助手，不需要账号。登录后可发布帖子、收藏攻略和同步个人偏好。",
        inviteContent = "同步 FS_Web 访客登录页的邀请码区。邀请码仅供访客查看，格式为 6 位大写字母或数字，最多展示 6 个。",
        guideContent = "同步 FS_Web 访客攻略区的分类、标签、推荐文章和详情正文，适合未登录用户快速了解开荒、资源、阵容和角色养成。",
        boomHelperContent = "同步 FS_Web 布魔助手的快捷输入、标签筛选和候选结果。输入“火输领”等缩写可快速组合标签，最多选择 5 个。",
        entries = listOf(
            VisitorEntry("邀请码页面", "查看 6 位邀请码与完成状态", "invite"),
            VisitorEntry("布魔攻略页面", "查看推荐攻略、分类、标签和详情内容", "guide"),
            VisitorEntry("布魔助手页面", "使用招募标签、快捷输入和候选结果", "boom-helper")
        ),
        inviteCodes = normalizeInviteCodes(assistantRepository.inviteCodes()),
        guideCategories = listOf("全部", "新手指南", "关卡攻略", "阵容配队", "角色养成", "资源规划"),
        guideTags = listOf("开荒", "资源", "日常", "体力", "阵容", "定位", "属性", "机制", "养成", "技能"),
        guideArticles = guideRepository.guides(),
        recruitFilterGroups = listOf(
            RecruitFilterGroup("属性", listOf("火属性", "水属性", "风属性", "光属性", "暗属性")),
            RecruitFilterGroup("定位", listOf("攻击者", "治疗者", "守护者", "辅助者", "妨碍者")),
            RecruitFilterGroup("种族", listOf("人类", "魔族", "亚人")),
            RecruitFilterGroup("体型", listOf("小体型", "中体型")),
            RecruitFilterGroup("胸型", listOf("贫乳", "美乳", "巨乳")),
            RecruitFilterGroup("阶级", listOf("士兵", "菁英", "领袖")),
            RecruitFilterGroup("效果", listOf("防御", "干扰", "输出", "保护", "回复", "支援", "削弱", "爆发力", "生存力", "越战越强", "群体攻击", "回击"))
        ),
        recruitCandidates = assistantRepository.recruitCandidates(),
        recruitRateResults = emptyList()
    )

    override fun normalizeInviteCodes(codes: List<InviteCode>): List<InviteCode> =
        codes
            .map { it.copy(code = it.code.trim().uppercase(Locale.ROOT)) }
            .filter { isValidInviteCode(it.code) }
            .distinctBy { it.code }
            .take(6)

    override fun isValidInviteCode(code: String): Boolean =
        inviteCodePattern.matches(code.trim().uppercase(Locale.ROOT))

    override fun quickTags(input: String): Set<String> =
        input.mapNotNull { quickTagMap[it] }
            .distinct()
            .take(5)
            .toSet()

    override fun filterRecruitCandidates(tags: Set<String>): List<RecruitCandidate> {
        val orderedTags = orderedRecruitTags(tags)
        if (!orderedTags.contains("领袖")) {
            return emptyList()
        }

        val sourceTags = orderedTags
            .filterNot { it == "领袖" }
            .mapNotNull { recruitTagToSource[it] }
        val bestMatches = linkedMapOf<Int, RecruitSsrMatch>()

        for (combo in tagCombinations(sourceTags, 1) + tagCombinations(sourceTags, 2)) {
            val matches = recruitPool.filter { entry ->
                entry.rarity == "SSR" && combo.all { it in entry.tagSet }
            }
            if (matches.isEmpty()) continue
            val percent = 1.0 / matches.size
            matches.forEach { entry ->
                val existing = bestMatches[entry.id]
                if (existing == null || percent > existing.percent) {
                    bestMatches[entry.id] = RecruitSsrMatch(entry, percent, combo)
                }
            }
        }

        return bestMatches.values
            .sortedByDescending { it.percent }
            .map { match ->
                RecruitCandidate(
                    id = match.entry.id.toString(),
                    name = recruitNameById[match.entry.id] ?: match.entry.name,
                    rarity = match.entry.rarity,
                    tags = listOf("领袖") + match.tags.map { sourceTagToRecruit[it] ?: it },
                    rate = "${(match.percent * 100).toInt()}%"
                )
            }
    }

    override fun filterRecruitRateResults(tags: Set<String>): List<RecruitRateResult> {
        val sourceTags = orderedRecruitTags(tags)
            .filterNot { it == "领袖" }
            .mapNotNull { recruitTagToSource[it] }
        if (sourceTags.isEmpty()) {
            return emptyList()
        }

        return (tagCombinations(sourceTags, 1) + tagCombinations(sourceTags, 2) + tagCombinations(sourceTags, 3))
            .map { combo -> combo to findSrPercent(combo) }
            .filter { (_, percent) -> percent > 0.0 }
            .sortedByDescending { (_, percent) -> percent }
            .map { (combo, percent) ->
                RecruitRateResult(
                    rarity = "SR",
                    tags = combo.map { sourceTagToRecruit[it] ?: it },
                    rate = formatRecruitPercent(percent)
                )
            }
            .take(20)
    }

    private fun orderedRecruitTags(tags: Set<String>): List<String> =
        recruitTagOrder.filter { it in tags }

    private fun tagCombinations(tags: List<String>, size: Int): List<List<String>> {
        if (tags.size < size) return emptyList()
        if (size == 1) return tags.map { listOf(it) }

        val result = mutableListOf<List<String>>()
        fun walk(start: Int, selected: List<String>) {
            if (selected.size == size) {
                result.add(selected)
                return
            }
            for (index in start until tags.size) {
                walk(index + 1, selected + tags[index])
            }
        }
        walk(0, emptyList())
        return result
    }

    private fun findSrPercent(tags: List<String>): Double {
        val filtered = recruitPool.filter { entry ->
            entry.rarity != "SSR" && tags.all { it in entry.tagSet }
        }
        if (filtered.isEmpty()) return 0.0

        var srCount = 0
        var total = 0
        filtered.forEach { entry ->
            when (entry.rarity) {
                "SR" -> {
                    srCount += 1
                    total += 1
                }
                "R" -> total += 10
                "N" -> total += 30
            }
        }
        return if (total == 0) 0.0 else srCount.toDouble() / total
    }

    private fun formatRecruitPercent(percent: Double): String {
        val value = percent * 100
        val pattern = when {
            value >= 100 -> "%.0f"
            value >= 10 -> "%.1f"
            else -> "%.2f"
        }
        return pattern.format(Locale.US, value) + "%"
    }
}

private data class RecruitPoolEntry(
    val id: Int,
    val name: String,
    val rarity: String,
    val tags: String
) {
    val tagSet: Set<String> = tags.split(" ").toSet()
}

private data class RecruitSsrMatch(
    val entry: RecruitPoolEntry,
    val percent: Double,
    val tags: List<String>
)

class FakeUserRepository : UserRepository {
    override fun profile(): UserProfile = UserProfile(
        id = "u1",
        nickname = "浮生旅人",
        level = 1,
        bio = "关注攻略、阵容和全域招募。",
        badges = listOf("攻略收藏家", "社区活跃", "招募协作"),
        likedCount = 0,
        followingCount = 0,
        followersCount = 0,
        experience = 0,
        nextLevelExperience = 100
    )

    override fun messages(): List<MessageItem> = listOf(
        MessageItem("m1", "审核", "你的招募申请已通过", "治疗位全域招募已完成审核。", "刚刚", true),
        MessageItem("m2", "评论", "有人回复了你的帖子", "关于开荒阵容的讨论有新回复。", "10分钟前", true),
        MessageItem("m3", "点赞", "攻略获得收藏", "布魔开荒路线总览被 12 人收藏。", "今天", false),
        MessageItem("m4", "系统", "举报处理完成", "你提交的举报已处理。", "昨天", false)
    )

    override fun favorites(): List<FavoriteItem> = listOf(
        FavoriteItem("f1", "布魔开荒路线总览", "攻略", "适合新版本前七天。"),
        FavoriteItem("f2", "低配控制队", "阵容", "稳定控制链搭配。"),
        FavoriteItem("f3", "青岚角色详情", "角色", "辅助定位与技能说明。")
    )
}
