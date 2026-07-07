package com.fusheng.community.data.repository

import com.fusheng.community.data.model.AssistantToolRole
import com.fusheng.community.data.model.AssistantToolTeam
import com.fusheng.community.data.model.AssistantToolTeamMember
import com.fusheng.community.data.model.FavoriteItem
import com.fusheng.community.data.model.MessageItem
import com.fusheng.community.data.model.Post
import com.fusheng.community.data.model.UserProfile
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URLEncoder
import java.net.URL

class ApiUserRepository(
    private val currentProfile: () -> UserProfile?,
    private val baseUrls: List<String> = listOf(
        "http://10.0.2.2:5177",
        "http://127.0.0.1:5177",
        "http://localhost:5177"
    )
) : UserRepository {
    override fun profile(): UserProfile =
        currentProfile() ?: UserProfile(
            id = "",
            nickname = "未登录用户",
            level = 1,
            bio = "当前为访客模式，只能浏览公开内容。",
            badges = emptyList(),
            likedCount = 0,
            followingCount = 0,
            followersCount = 0,
            experience = 0,
            nextLevelExperience = 100
        )

    override fun messages(): List<MessageItem> =
        requestUserArray("/api/user/messages").toMessageItems()

    override fun favorites(): List<FavoriteItem> =
        requestUserArray("/api/user/favorites").toFavoriteItems()

    override fun posts(): List<Post> =
        requestUserArray("/api/user/posts").toPosts()

    override fun browsingHistory(): List<FavoriteItem> =
        requestUserArray("/api/user/history").toFavoriteItems()

    override fun savedTeams(): List<AssistantToolTeam> =
        requestUserArray("/api/user/teams").toTeams()

    override fun saveTeam(roleIds: List<String>, bonds: Map<String, Int>): AssistantToolTeam? {
        val userId = currentProfile()?.id?.takeIf { it.isNotBlank() } ?: return null
        if (roleIds.size != 5) return null
        return runCatching {
            val response = requestJson(
                method = "POST",
                path = "/api/user/teams",
                payload = JSONObject()
                    .put("userId", userId)
                    .put("ids", JSONArray(roleIds))
                    .put("bonds", JSONObject(bonds))
            )
            response.optJSONObject("data")?.toTeam(1)
        }.getOrNull()
    }

    override fun deleteTeam(teamId: String): Boolean {
        val userId = currentProfile()?.id?.takeIf { it.isNotBlank() } ?: return false
        if (teamId.isBlank()) return false
        return runCatching {
            val path = "/api/user/teams?userId=${URLEncoder.encode(userId, Charsets.UTF_8.name())}" +
                "&id=${URLEncoder.encode(teamId, Charsets.UTF_8.name())}"
            requestJson(method = "DELETE", path = path).optBoolean("success", false)
        }.getOrDefault(false)
    }

    override fun feedback(): List<FavoriteItem> =
        requestUserArray("/api/user/feedback").toFeedbackItems()

    override fun submitFeedback(type: String, title: String, content: String): Boolean {
        val userId = currentProfile()?.id?.takeIf { it.isNotBlank() } ?: return false
        return runCatching {
            requestJson(
                method = "POST",
                path = "/api/user/feedback",
                payload = JSONObject()
                    .put("userId", userId)
                    .put("type", type)
                    .put("title", title)
                    .put("content", content)
            ).optBoolean("success", false)
        }.getOrDefault(false)
    }

    private fun requestUserArray(path: String): JSONArray? {
        val userId = currentProfile()?.id?.takeIf { it.isNotBlank() } ?: return JSONArray()
        return runCatching {
            val query = "userId=${URLEncoder.encode(userId, Charsets.UTF_8.name())}"
            requestJson("GET", "$path?$query").optJSONArray("data") ?: JSONArray()
        }.getOrDefault(JSONArray())
    }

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
                throw IllegalStateException(json.optString("message", json.optString("error", "user api error")))
            } catch (error: Exception) {
                lastError = error
            }
        }
        throw lastError ?: IllegalStateException("user api unavailable")
    }

    private fun JSONArray?.toMessageItems(): List<MessageItem> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index ->
            optJSONObject(index)?.let { item ->
                MessageItem(
                    id = item.optString("id"),
                    type = item.optString("type"),
                    title = item.optString("title"),
                    content = item.optString("content"),
                    time = item.optString("time"),
                    unread = item.optBoolean("unread", false)
                )
            }
        }
    }

    private fun JSONArray?.toFavoriteItems(): List<FavoriteItem> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index ->
            optJSONObject(index)?.let { item ->
                FavoriteItem(
                    id = item.optString("id"),
                    title = item.optString("title"),
                    type = item.optString("type"),
                    summary = item.optString("summary")
                )
            }
        }
    }

    private fun JSONArray?.toPosts(): List<Post> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index ->
            optJSONObject(index)?.let { item ->
                Post(
                    id = item.optString("id"),
                    author = item.optString("author"),
                    title = item.optString("title"),
                    content = item.optString("content"),
                    topic = item.optString("topic"),
                    likes = item.optInt("likes", 0),
                    comments = item.optInt("comments", 0),
                    isPinned = item.optBoolean("isPinned", false)
                )
            }
        }
    }

    private fun JSONArray?.toFeedbackItems(): List<FavoriteItem> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index ->
            optJSONObject(index)?.let { item ->
                FavoriteItem(
                    id = item.optString("id"),
                    title = item.optString("title"),
                    type = item.optString("type"),
                    summary = listOf(item.optString("status"), item.optString("time"))
                        .filter { it.isNotBlank() }
                        .joinToString(" · ")
                )
            }
        }
    }

    private fun JSONArray?.toTeams(): List<AssistantToolTeam> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index ->
            optJSONObject(index)?.let { item ->
                item.toTeam(index + 1)
            }
        }
    }

    private fun JSONObject.toTeam(defaultRank: Int): AssistantToolTeam = AssistantToolTeam(
        id = optString("id"),
        rank = optInt("rank", defaultRank),
        name = optString("name"),
        damage = optString("damage"),
        damageValue = optLong("damageValue", 0L),
        rounds = optString("rounds"),
        members = optJSONArray("members").toMembers(),
        actionRows = optJSONArray("actionRows").toStringList()
    )

    private fun JSONArray?.toMembers(): List<AssistantToolTeamMember> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { index ->
            optJSONObject(index)?.let { item ->
                val role = item.optJSONObject("role") ?: JSONObject()
                AssistantToolTeamMember(
                    role = AssistantToolRole(
                        id = role.optString("id"),
                        name = role.optString("name"),
                        rarity = role.optString("rarity", "SSR"),
                        element = role.optString("element"),
                        role = role.optString("role"),
                        imageUrl = role.optString("imageUrl"),
                        hp = role.optInt("hp", 0),
                        atk = role.optInt("atk", 0),
                        cd = role.optInt("cd", 0)
                    ),
                    bond = item.optInt("bond", 1)
                )
            }
        }
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return (0 until length()).map { index -> optString(index) }.filter { it.isNotBlank() }
    }
}
