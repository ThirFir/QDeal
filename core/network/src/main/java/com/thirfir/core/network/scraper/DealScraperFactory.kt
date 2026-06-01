package com.thirfir.core.network.scraper

import javax.inject.Inject

interface DealScraperFactory {
    fun create(): List<DealScraper>
}

internal class DealScraperFactoryImpl @Inject constructor(
    private val algumonScraper: AlgumonDealScraper,
) : DealScraperFactory {

    override fun create(): List<DealScraper> {
        return listOf(algumonScraper)
    }
}