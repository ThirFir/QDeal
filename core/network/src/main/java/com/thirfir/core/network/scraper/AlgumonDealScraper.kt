package com.thirfir.core.network.scraper

import com.thirfir.core.network.response.DealResponse
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import org.jsoup.Jsoup
import java.time.LocalDateTime
import javax.inject.Inject

internal class AlgumonDealScraper @Inject constructor(
    private val json: Json
) : DealScraper {

    override fun scrape(since: LocalDateTime): List<DealResponse> {
        val responses = mutableListOf<DealResponse>()
        val seenCursors = mutableSetOf<String>()
        var cursor: String? = null

        while (true) {
            val page = fetchPage(cursor)
            val freshDeals = page.deals.filter { deal ->
                !deal.createdAt.isBefore(since)
            }

            responses += freshDeals.map { it.toResponse() }

            if (
                page.deals.isEmpty() ||
                page.deals.any { it.createdAt.isBefore(since) } ||
                !page.hasNext
            ) {
                break
            }

            val nextCursor = page.endCursor ?: break
            if (!seenCursors.add(nextCursor)) break
            cursor = nextCursor
        }

        return responses
    }

    private fun fetchPage(cursor: String?): AlgumonPage {
        val url = buildString {
            append(BASE_URL)
            append(DEAL_DATA_PATH)
            if (cursor != null) append("?cursor=").append(cursor)
        }

        val body = Jsoup.connect(url)
            .userAgent(USER_AGENT)
            .ignoreContentType(true)
            .timeout(TIMEOUT_MILLIS)
            .execute()
            .body()

        return parsePage(body)
    }

    private fun parsePage(body: String): AlgumonPage {
        val root = json.parseToJsonElement(body) as? JsonObject ?: return AlgumonPage()
        val nodes = root["nodes"] as? JsonArray ?: return AlgumonPage()

        for (node in nodes) {
            val data = (node as? JsonObject)?.get("data") as? JsonArray ?: continue
            val decoded = decodeSvelteData(data, ROOT_DATA_INDEX) as? JsonObject ?: continue
            val deals = decoded["deals"] as? JsonObject ?: continue
            val contents = deals["contents"] as? JsonArray ?: JsonArray(emptyList())

            return AlgumonPage(
                deals = contents.mapNotNull { (it as? JsonObject)?.toAlgumonDeal() },
                endCursor = deals.string("endCursor"),
                hasNext = deals.boolean("hasNext"),
            )
        }

        return AlgumonPage()
    }

    private fun decodeSvelteData(values: JsonArray, index: Int): JsonElement {
        if (index < 0 || index >= values.size) return JsonNull

        return when (val raw = values[index]) {
            is JsonObject -> buildJsonObject {
                raw.forEach { (key, value) ->
                    val reference = value.referenceIndex()
                    put(key, if (reference == null) value else decodeSvelteData(values, reference))
                }
            }

            is JsonArray -> buildJsonArray {
                raw.forEach { value ->
                    val reference = value.referenceIndex()
                    add(if (reference == null) value else decodeSvelteData(values, reference))
                }
            }

            else -> raw
        }
    }

    private fun JsonObject.toAlgumonDeal(): AlgumonDeal? {
        val id = int("id") ?: return null
        val title = string("title")?.takeIf { it.isNotBlank() } ?: return null
        val createdAtText = string("createdAt").orEmpty()
        val createdAt = createdAtText
            .takeIf { it.isNotBlank() }
            ?.let { value -> runCatching { LocalDateTime.parse(value) }.getOrNull() }
            ?: return null

        return AlgumonDeal(
            id = id,
            title = title,
            category = DEFAULT_CATEGORY,
            price = parseWon(string("price")),
            deliveryCharge = parseDeliveryCharge(string("deliveryInfo")),
            shop = nonBlankString("storeName") ?: string("siteName").orEmpty(),
            originalUrl = string("originalUrl").orEmpty(),
            imageUrl = string("thumbnailUrl").orEmpty(),
            createdAt = createdAt,
        )
    }

    private fun AlgumonDeal.toResponse(): DealResponse {
        return DealResponse(
            id = id,
            title = title,
            category = category,
            price = price,
            deliveryCharge = deliveryCharge,
            shop = shop,
            link = resolveFinalLink(originalUrl) ?: originalUrl.ifBlank { "$BASE_URL/n/deal/$id" },
            imageUrl = imageUrl,
            uploadedAt = createdAt,
        )
    }

    private fun JsonObject.string(name: String): String? {
        return (get(name) as? JsonPrimitive)?.contentOrNull
    }

    private fun JsonObject.nonBlankString(name: String): String? {
        return string(name)?.takeIf { it.isNotBlank() }
    }

    private fun JsonObject.int(name: String): Int? {
        return string(name)?.toIntOrNull()
    }

    private fun JsonObject.boolean(name: String): Boolean {
        return string(name)?.toBooleanStrictOrNull() ?: false
    }

    private fun JsonElement.referenceIndex(): Int? {
        return (this as? JsonPrimitive)?.contentOrNull?.toIntOrNull()
    }

    private fun parseWon(priceText: String?): Int {
        return priceText
            ?.let(WON_REGEX::find)
            ?.value
            ?.replace(",", "")
            ?.toIntOrNull()
            ?: 0
    }

    private fun parseDeliveryCharge(deliveryText: String?): Int {
        if (deliveryText.isNullOrBlank()) return 0
        return parseWon(deliveryText)
    }

    private fun resolveFinalLink(originalUrl: String): String? {
        if (originalUrl.isBlank()) return null

        return runCatching {
            val body = Jsoup.connect(originalUrl)
                .userAgent(USER_AGENT)
                .ignoreContentType(true)
                .timeout(TIMEOUT_MILLIS)
                .execute()
                .body()

            LOCATION_HREF_REGEX
                .find(body)
                ?.groupValues
                ?.get(1)
                ?.takeIf { it.isNotBlank() }
                ?: Jsoup.parse(body, originalUrl)
                    .selectFirst("a[href]")
                    ?.absUrl("href")
                    ?.takeIf { it.isNotBlank() }
        }.getOrNull()
    }

    private data class AlgumonPage(
        val deals: List<AlgumonDeal> = emptyList(),
        val endCursor: String? = null,
        val hasNext: Boolean = false,
    )

    private data class AlgumonDeal(
        val id: Int,
        val title: String,
        val category: String,
        val price: Int,
        val deliveryCharge: Int,
        val shop: String,
        val originalUrl: String,
        val imageUrl: String,
        val createdAt: LocalDateTime,
    )

    private companion object {
        private const val BASE_URL = "https://www.algumon.com"
        private const val DEAL_DATA_PATH = "/n/deal/__data.json"
        private const val DEFAULT_CATEGORY = "OTHERS"
        private const val ROOT_DATA_INDEX = 0
        private const val TIMEOUT_MILLIS = 10_000
        private const val USER_AGENT = "Mozilla/5.0 (compatible; QDeal/1.0)"
        private val LOCATION_HREF_REGEX = Regex("""(?:window\.)?location(?:\.href)?\s*=\s*["']([^"']+)["']""")
        private val WON_REGEX = Regex("""\d[\d,]*""")
    }
}
