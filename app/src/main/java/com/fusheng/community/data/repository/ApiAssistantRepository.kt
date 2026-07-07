package com.fusheng.community.data.repository

import com.fusheng.community.data.model.AssistantToolRole
import com.fusheng.community.data.model.AssistantToolSimulation
import com.fusheng.community.data.model.AssistantToolTeam
import com.fusheng.community.data.model.AssistantToolTeamMember
import com.fusheng.community.data.model.InviteCode
import com.fusheng.community.data.model.RecruitCandidate
import com.fusheng.community.data.model.RecruitRecord
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class ApiAssistantRepository(
    private val baseUrls: List<String> = listOf(
        "http://10.0.2.2:5177",
        "http://127.0.0.1:5177",
        "http://localhost:5177"
    ),
    private val fallback: AssistantRepository = FakeAssistantRepository()
) : AssistantRepository {
    override fun recruitRecords(): List<RecruitRecord> = fallback.recruitRecords()

    override fun inviteCodes(): List<InviteCode> = fallback.inviteCodes()

    override fun recruitCandidates(): List<RecruitCandidate> = fallback.recruitCandidates()

    override fun roles(): List<AssistantToolRole> =
        runCatching {
            requestJson("GET", "/api/assistant/characters")
                .optJSONArray("data")
                .toRoleList { it.toRole() }
        }.getOrElse { fallback.roles() }

    override fun teams(limit: Int): List<AssistantToolTeam> =
        runCatching {
            requestJson("GET", "/api/assistant/teams?limit=$limit")
                .optJSONArray("data")
                .toTeamList { it.toTeam() }
        }.getOrElse { fallback.teams(limit) }

    override fun searchTeams(selectedIds: List<String>, bannedIds: List<String>, limit: Int): List<AssistantToolTeam> =
        runCatching {
            requestJson(
                method = "POST",
                path = "/api/assistant/search",
                payload = JSONObject()
                    .put("selectedIds", JSONArray(selectedIds))
                    .put("bannedIds", JSONArray(bannedIds))
                    .put("limit", limit)
            ).optJSONArray("data").toTeamList { it.toTeam() }
        }.getOrElse { fallback.searchTeams(selectedIds, bannedIds, limit) }

    override fun recommendTeams(
        ownedIds: List<String>,
        requiredIds: List<String>,
        excludedIds: List<String>,
        bonds: Map<String, Int>,
        limit: Int
    ): List<AssistantToolTeam> =
        runCatching {
            requestJson(
                method = "POST",
                path = "/api/assistant/recommend",
                payload = JSONObject()
                    .put("ownedIds", JSONArray(ownedIds))
                    .put("requiredIds", JSONArray(requiredIds))
                    .put("excludedIds", JSONArray(excludedIds))
                    .put("bonds", JSONObject(bonds))
                    .put("limit", limit)
            ).optJSONArray("data").toTeamList { it.toTeam() }
        }.getOrElse { fallback.recommendTeams(ownedIds, requiredIds, excludedIds, bonds, limit) }

    override fun simulateTeam(ids: List<String>, bonds: Map<String, Int>, teamId: String?): AssistantToolSimulation =
        runCatching {
            val payload = JSONObject()
                .put("ids", JSONArray(ids))
                .put("bonds", JSONObject(bonds))
            if (!teamId.isNullOrBlank()) payload.put("teamId", teamId)
            val data = requestJson("POST", "/api/assistant/simulate", payload).optJSONObject("data") ?: JSONObject()
            data.toSimulation()
        }.getOrElse { fallback.simulateTeam(ids, bonds, teamId) }

    private fun requestJson(method: String, path: String, payload: JSONObject? = null): JSONObject {
        var lastError: Exception? = null
        baseUrls.forEach { baseUrl ->
            try {
                val connection = (URL("$baseUrl$path").openConnection() as HttpURLConnection).apply {
                    requestMethod = method
                    connectTimeout = 2500
                    readTimeout = 5000
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                    if (payload != null) doOutput = true
                }
                if (payload != null) {
                    OutputStreamWriter(connection.outputStream, Charsets.UTF_8).use { writer ->
                        writer.write(payload.toString())
                    }
                }
                val status = connection.responseCode
                val stream = if (status in 200..299) connection.inputStream else connection.errorStream
                val body = BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
                val json = JSONObject(body.ifBlank { "{}" })
                if (status in 200..299 && json.optBoolean("success", true)) return json
                throw IllegalStateException(json.optString("message", json.optString("error", "assistant api error")))
            } catch (error: Exception) {
                lastError = error
            }
        }
        throw lastError ?: IllegalStateException("assistant api unavailable")
    }

    private fun JSONObject.toRole(): AssistantToolRole = AssistantToolRole(
        id = optString("id"),
        name = optString("name", optString("rawName", optString("id"))),
        rarity = optString("rarity", "SSR"),
        element = optString("element", "未知属性"),
        role = optString("role", "未知定位"),
        imageUrl = optString("imageUrl"),
        hp = optInt("hp", 0),
        atk = optInt("atk", 0),
        cd = optInt("cd", 0)
    )

    private fun JSONObject.toTeam(): AssistantToolTeam = AssistantToolTeam(
        id = optString("id"),
        rank = optInt("rank", 0),
        name = optString("name", "本地队伍"),
        damage = optString("damage", "0"),
        damageValue = optLong("damageValue", 0L),
        rounds = optString("rounds", ""),
        members = optJSONArray("members").toMemberList { item ->
            AssistantToolTeamMember(
                role = item.optJSONObject("role")?.toRole() ?: AssistantToolRole("", "未知角色", "SSR", "未知属性", "未知定位"),
                bond = item.optInt("bond", 5)
            )
        },
        actionRows = optJSONArray("actionRows").toStringList()
    )

    private fun JSONObject.toSimulation(): AssistantToolSimulation = AssistantToolSimulation(
        damage = optString("damage", "0"),
        damageValue = optLong("damageValue", 0L),
        bossHpText = optString("bossHpText", "108.54亿"),
        currentTurn = optInt("currentTurn", 1),
        rounds = optString("rounds", ""),
        actionRows = optJSONArray("actionRows").toStringList(),
        engine = optString("engine", "local-api")
    )

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return (0 until length()).map { index -> optString(index) }.filter { it.isNotBlank() }
    }

    private fun JSONArray?.toRoleList(transform: (JSONObject) -> AssistantToolRole): List<AssistantToolRole> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index -> optJSONObject(index)?.let(transform) }
    }

    private fun JSONArray?.toTeamList(transform: (JSONObject) -> AssistantToolTeam): List<AssistantToolTeam> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index -> optJSONObject(index)?.let(transform) }
    }

    private fun JSONArray?.toMemberList(transform: (JSONObject) -> AssistantToolTeamMember): List<AssistantToolTeamMember> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index -> optJSONObject(index)?.let(transform) }
    }
}
