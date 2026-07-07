package com.fusheng.community.data.model

data class UserProfile(
    val id: String,
    val nickname: String,
    val level: Int,
    val bio: String,
    val badges: List<String>,
    val likedCount: Int = 0,
    val followingCount: Int = 0,
    val followersCount: Int = 0,
    val experience: Int = 0,
    val nextLevelExperience: Int = 100
)

data class AuthResult(
    val success: Boolean,
    val message: String,
    val token: String? = null,
    val profile: UserProfile? = null
)

data class Post(
    val id: String,
    val author: String,
    val title: String,
    val content: String,
    val topic: String,
    val likes: Int,
    val comments: Int,
    val isPinned: Boolean = false
)

data class Guide(
    val id: String,
    val title: String,
    val summary: String,
    val category: String,
    val version: String,
    val author: String,
    val tags: List<String>,
    val updatedAt: String,
    val recommended: Boolean = false,
    val content: List<String> = emptyList()
)

data class GameCharacter(
    val id: String,
    val name: String,
    val role: String,
    val rarity: String,
    val element: String,
    val description: String
)

data class MessageItem(
    val id: String,
    val type: String,
    val title: String,
    val content: String,
    val time: String,
    val unread: Boolean
)

data class RecruitRecord(
    val id: String,
    val title: String,
    val status: String,
    val progress: Int,
    val note: String
)

data class InviteCode(
    val code: String,
    val completed: Boolean,
    val note: String
)

data class RecruitCandidate(
    val id: String,
    val name: String,
    val rarity: String,
    val tags: List<String>,
    val rate: String
)

data class RecruitRateResult(
    val rarity: String,
    val tags: List<String>,
    val rate: String
)

data class AssistantToolRole(
    val id: String,
    val name: String,
    val rarity: String,
    val element: String,
    val role: String,
    val imageUrl: String = "",
    val hp: Int = 0,
    val atk: Int = 0,
    val cd: Int = 0
)

data class AssistantToolTeamMember(
    val role: AssistantToolRole,
    val bond: Int
)

data class AssistantToolTeam(
    val id: String,
    val rank: Int,
    val name: String,
    val damage: String,
    val damageValue: Long,
    val rounds: String,
    val members: List<AssistantToolTeamMember>,
    val actionRows: List<String> = emptyList()
)

data class AssistantToolSimulation(
    val damage: String,
    val damageValue: Long,
    val bossHpText: String,
    val currentTurn: Int,
    val rounds: String,
    val actionRows: List<String>,
    val engine: String
)

data class RecruitFilterGroup(
    val title: String,
    val options: List<String>
)

data class VisitorEntry(
    val title: String,
    val description: String,
    val destinationKey: String
)

data class VisitorLoginPage(
    val websiteName: String,
    val content: String,
    val inviteContent: String,
    val guideContent: String,
    val boomHelperContent: String,
    val entries: List<VisitorEntry>,
    val inviteCodes: List<InviteCode>,
    val guideCategories: List<String>,
    val guideTags: List<String>,
    val guideArticles: List<Guide>,
    val recruitFilterGroups: List<RecruitFilterGroup>,
    val recruitCandidates: List<RecruitCandidate>,
    val recruitRateResults: List<RecruitRateResult>
)

data class FavoriteItem(
    val id: String,
    val title: String,
    val type: String,
    val summary: String
)

data class ReportRecord(
    val id: String,
    val target: String,
    val reason: String,
    val status: String
)
