package com.fusheng.community.data.repository

import com.fusheng.community.data.model.AuthResult
import com.fusheng.community.data.model.AssistantToolRole
import com.fusheng.community.data.model.AssistantToolSimulation
import com.fusheng.community.data.model.AssistantToolTeam
import com.fusheng.community.data.model.FavoriteItem
import com.fusheng.community.data.model.GameCharacter
import com.fusheng.community.data.model.Guide
import com.fusheng.community.data.model.InviteCode
import com.fusheng.community.data.model.MessageItem
import com.fusheng.community.data.model.Post
import com.fusheng.community.data.model.RecruitCandidate
import com.fusheng.community.data.model.RecruitRecord
import com.fusheng.community.data.model.RecruitRateResult
import com.fusheng.community.data.model.ReportRecord
import com.fusheng.community.data.model.UserProfile
import com.fusheng.community.data.model.VisitorLoginPage

interface CommunityRepository {
    fun posts(): List<Post>
    fun postCategories(): List<String> = listOf("阵容搭配", "活动情报", "招募记录", "攻略心得", "问题求助")
    fun reports(): List<ReportRecord>
}

interface GuideRepository {
    fun guides(): List<Guide>
    fun characters(): List<GameCharacter>
}

interface AssistantRepository {
    fun recruitRecords(): List<RecruitRecord>
    fun inviteCodes(): List<InviteCode>
    fun recruitCandidates(): List<RecruitCandidate>
    fun roles(): List<AssistantToolRole>
    fun teams(limit: Int = 20): List<AssistantToolTeam>
    fun searchTeams(
        selectedIds: List<String>,
        bannedIds: List<String> = emptyList(),
        limit: Int = 20
    ): List<AssistantToolTeam>
    fun recommendTeams(
        ownedIds: List<String>,
        requiredIds: List<String> = emptyList(),
        excludedIds: List<String> = emptyList(),
        bonds: Map<String, Int> = emptyMap(),
        limit: Int = 20
    ): List<AssistantToolTeam>
    fun simulateTeam(
        ids: List<String>,
        bonds: Map<String, Int>,
        teamId: String? = null
    ): AssistantToolSimulation
}

interface VisitorRepository {
    fun loginPage(): VisitorLoginPage
    fun normalizeInviteCodes(codes: List<InviteCode>): List<InviteCode>
    fun isValidInviteCode(code: String): Boolean
    fun quickTags(input: String): Set<String>
    fun filterRecruitCandidates(tags: Set<String>): List<RecruitCandidate>
    fun filterRecruitRateResults(tags: Set<String>): List<RecruitRateResult>
}

interface AuthRepository {
    fun login(account: String, password: String): AuthResult
    fun register(account: String, nickname: String, password: String): AuthResult
}

interface UserRepository {
    fun profile(): UserProfile
    fun messages(): List<MessageItem>
    fun favorites(): List<FavoriteItem>
    fun posts(): List<Post> = emptyList()
    fun browsingHistory(): List<FavoriteItem> = emptyList()
    fun savedTeams(): List<AssistantToolTeam> = emptyList()
    fun saveTeam(roleIds: List<String>, bonds: Map<String, Int>): AssistantToolTeam? = null
    fun deleteTeam(teamId: String): Boolean = false
    fun feedback(): List<FavoriteItem> = emptyList()
    fun submitFeedback(type: String, title: String, content: String): Boolean = false
}
