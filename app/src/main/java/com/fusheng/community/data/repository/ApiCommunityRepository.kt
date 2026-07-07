package com.fusheng.community.data.repository

import com.fusheng.community.data.model.Post
import com.fusheng.community.data.model.ReportRecord
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class ApiCommunityRepository(
    private val baseUrls: List<String> = listOf(
        "http://10.0.2.2:5177",
        "http://127.0.0.1:5177",
        "http://localhost:5177"
    ),
    private val fallback: CommunityRepository = FakeCommunityRepository()
) : CommunityRepository {
    override fun posts(): List<Post> = fallback.posts()

    override fun postCategories(): List<String> =
        runCatching {
            requestJson("/api/community/categories")
                .optJSONArray("data")
                .toStringList()
                .ifEmpty { fallback.postCategories() }
        }.getOrElse { fallback.postCategories() }

    override fun reports(): List<ReportRecord> = fallback.reports()

    private fun requestJson(path: String): JSONObject {
        var lastError: Exception? = null
        baseUrls.forEach { baseUrl ->
            try {
                val connection = (URL("$baseUrl$path").openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 2500
                    readTimeout = 5000
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                }
                val status = connection.responseCode
                val stream = if (status in 200..299) connection.inputStream else connection.errorStream
                val body = BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
                val json = JSONObject(body.ifBlank { "{}" })
                if (status in 200..299 && json.optBoolean("success", true)) return json
                throw IllegalStateException(json.optString("message", json.optString("error", "community api error")))
            } catch (error: Exception) {
                lastError = error
            }
        }
        throw lastError ?: IllegalStateException("community api unavailable")
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return (0 until length()).map { index -> optString(index) }.filter { it.isNotBlank() }
    }
}
