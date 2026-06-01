package com.thirfir.core.network.scraper

import com.thirfir.core.network.response.DealResponse
import java.time.LocalDateTime

sealed interface DealScraper {

    fun scrape(since: LocalDateTime): List<DealResponse>
}
