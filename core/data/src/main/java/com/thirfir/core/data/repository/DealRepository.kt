package com.thirfir.core.data.repository

import com.thirfir.core.model.Deal
import java.time.LocalDateTime

interface DealRepository {

    suspend fun getDeals(since: LocalDateTime): Result<List<Deal>>
}
