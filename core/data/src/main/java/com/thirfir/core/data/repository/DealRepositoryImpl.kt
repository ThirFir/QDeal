package com.thirfir.core.data.repository

import com.thirfir.core.common.IODispatcher
import com.thirfir.core.data.mapper.toDeal
import com.thirfir.core.model.Deal
import com.thirfir.core.network.scraper.DealScraperFactory
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import java.time.LocalDateTime
import javax.inject.Inject

internal class DealRepositoryImpl @Inject constructor(
    dealScraperFactory: DealScraperFactory,
    @param:IODispatcher private val dispatcher: CoroutineDispatcher
) : DealRepository {

    private val scope = CoroutineScope(dispatcher)
    private val scrapers = dealScraperFactory.create()

    override suspend fun getDeals(since: LocalDateTime): Result<List<Deal>> {
        return runCatching {
            scrapers.map { scraper ->
                scope.async {
                    scraper.scrape(since).map { response -> response.toDeal() }
                }
            }.awaitAll().flatten()
        }
    }
}
