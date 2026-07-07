package com.fusheng.community.data.repository

import com.fusheng.community.data.model.AuthResult
import com.fusheng.community.data.model.UserProfile
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

class ApiAuthRepository(
    private val baseUrls: List<String> = listOf(
        "http://10.0.2.2:5177",
        "http://127.0.0.1:5177",
        "http://localhost:5177"
    )
) : AuthRepository {
    override fun login(account: String, password: String): AuthResult =
        requestAuth(
            path = "/api/auth/login",
            payload = JSONObject()
                .put("account", account)
                .put("passwordHash", sha256Hex(password))
        )

    override fun register(account: String, nickname: String, password: String): AuthResult =
        requestAuth(
            path = "/api/auth/register",
            payload = JSONObject()
                .put("account", account)
                .put("nickname", nickname)
                .put("passwordHash", sha256Hex(password))
        )

    private fun requestAuth(path: String, payload: JSONObject): AuthResult {
        var lastError = "无法连接后台管理系统"
        baseUrls.forEach { baseUrl ->
            try {
                val connection = (URL("$baseUrl$path").openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 2500
                    readTimeout = 2500
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                }

                OutputStreamWriter(connection.outputStream, Charsets.UTF_8).use { writer ->
                    writer.write(payload.toString())
                }

                val status = connection.responseCode
                val stream = if (status in 200..299) connection.inputStream else connection.errorStream
                val body = BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
                val json = JSONObject(body.ifBlank { "{}" })
                if (status in 200..299) {
                    val user = json.optJSONObject("data")
                    return AuthResult(
                        success = true,
                        message = json.optString("message", "验证成功"),
                        token = json.optString("token").ifBlank { null },
                        profile = user?.toProfile()
                    )
                }
                return AuthResult(
                    success = false,
                    message = json.optString("error", json.optString("message", "验证失败"))
                )
            } catch (error: Exception) {
                lastError = error.message ?: "无法连接后台管理系统"
            }
        }
        return AuthResult(false, lastError)
    }

    private fun JSONObject.toProfile(): UserProfile = UserProfile(
        id = optString("id", "u0"),
        nickname = optString("nickname", "浮生玩家"),
        level = optInt("level", 1),
        bio = optString("bio", "浮生社区用户"),
        badges = listOf("已登录", optString("status", "正常")),
        likedCount = optInt("likedCount", 0),
        followingCount = optInt("followingCount", 0),
        followersCount = optInt("followersCount", 0),
        experience = optInt("experience", 0),
        nextLevelExperience = optInt("nextLevelExperience", 100).coerceAtLeast(1)
    )

    private fun sha256Hex(value: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(value.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it.toInt() and 0xff) }
    }
}
