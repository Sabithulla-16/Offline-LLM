package com.example.llama.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.text.Html
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

private const val TAG = "WebSearchClient"

data class WebSearchResult(
    val title: String,
    val snippet: String,
    val url: String,
)

class WebSearchClient(
    private val context: Context,
) {
    private val client = OkHttpClient.Builder()
        .callTimeout(15, TimeUnit.SECONDS)
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(12, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    fun isOnline(): Boolean {
        return try {
            val connectivity = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val network = connectivity.activeNetwork ?: return false
            val capabilities = connectivity.getNetworkCapabilities(network) ?: return false
            capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
        } catch (e: Exception) {
            false
        }
    }

    suspend fun search(query: String, maxResults: Int = 5): List<WebSearchResult> = withContext(Dispatchers.IO) {
        Log.d(TAG, "Starting web search for: $query")

        val ddgResults = searchDuckDuckGo(query, maxResults)
        if (ddgResults.isNotEmpty()) {
            Log.d(TAG, "Found ${ddgResults.size} results from DDG")
            return@withContext ddgResults
        }

        Log.w(TAG, "No results found from DuckDuckGo")
        listOf(buildFallbackResult(query))
    }

    private suspend fun searchDuckDuckGo(query: String, maxResults: Int): List<WebSearchResult> {
        val url = "https://duckduckgo.com/html/".toHttpUrl().newBuilder()
            .addQueryParameter("q", query)
            .build()

        val request = Request.Builder()
            .url(url)
            .header("User-Agent", "Mozilla/5.0 (Linux; Android 12; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36")
            .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
            .header("Accept-Language", "en-US,en;q=0.9")
            .build()

        return runCatching {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return@use emptyList<WebSearchResult>()
                parseDuckDuckGoHtml(response.body?.string().orEmpty(), maxResults)
            }
        }.getOrElse { emptyList() }
    }

    private fun parseDuckDuckGoHtml(html: String, maxResults: Int): List<WebSearchResult> {
        val results = mutableListOf<WebSearchResult>()
        val resultRegex = Regex(
            "<a[^>]*class=\"result__a\"[^>]*href=\"([^\"]+)\"[^>]*>([\\s\\S]+?)</a>[\\s\\S]*?<a[^>]*class=\"result__snippet\"[^>]*>([\\s\\S]+?)</a>",
            RegexOption.IGNORE_CASE,
        )

        resultRegex.findAll(html).forEach { match ->
            if (results.size >= maxResults) return@forEach
            val url = normalizeUrl(match.groupValues[1])
            val title = decodeHtml(match.groupValues[2])
            val snippet = decodeHtml(match.groupValues[3])
            if (url.isNotBlank() && title.isNotBlank() && !url.contains("duckduckgo.com/")) {
                results.add(WebSearchResult(title, snippet, url))
            }
        }

        if (results.isNotEmpty()) return results

        val fallbackRegex = Regex(
            "<a[^>]*class=\"result__a\"[^>]*href=\"([^\"]+)\"[^>]*>([\\s\\S]+?)</a>[\\s\\S]*?<div[^>]*class=\"result__snippet\"[^>]*>([\\s\\S]+?)</div>",
            RegexOption.IGNORE_CASE,
        )
        fallbackRegex.findAll(html).forEach { match ->
            if (results.size >= maxResults) return@forEach
            val url = normalizeUrl(match.groupValues[1])
            val title = decodeHtml(match.groupValues[2])
            val snippet = decodeHtml(match.groupValues[3])
            if (url.isNotBlank() && title.isNotBlank() && !url.contains("duckduckgo.com/")) {
                results.add(WebSearchResult(title, snippet, url))
            }
        }
        return results
    }

    private fun decodeHtml(raw: String): String {
        if (raw.isBlank()) return ""
        return try {
            val plain = raw.replace(Regex("<[^>]*>"), "")
            Html.fromHtml(plain, Html.FROM_HTML_MODE_LEGACY).toString()
                .replace(Regex("\\s+"), " ")
                .trim()
        } catch (e: Exception) {
            raw.replace(Regex("<[^>]*>"), "").trim()
        }
    }

    private fun normalizeUrl(raw: String): String {
        if (raw.isBlank()) return ""
        var url = raw.trim()
        if (url.startsWith("//")) url = "https:$url"
        else if (url.startsWith("/")) url = "https://duckduckgo.com$url"

        val uddgIndex = url.indexOf("uddg=")
        if (uddgIndex != -1) {
            val encoded = url.substring(uddgIndex + 5).substringBefore("&")
            val decoded = runCatching { java.net.URLDecoder.decode(encoded, "UTF-8") }.getOrNull()
            if (!decoded.isNullOrBlank() && !decoded.contains("duckduckgo.com")) return decoded
        }
        return url
    }

    private fun buildFallbackResult(query: String): WebSearchResult {
        val url = "https://duckduckgo.com/?q=" +
            runCatching { java.net.URLEncoder.encode(query, "UTF-8") }.getOrNull().orEmpty()
        return WebSearchResult(
            title = "Open DuckDuckGo search",
            snippet = "Search results could not be parsed. Tap to open the search page.",
            url = url,
        )
    }
}
