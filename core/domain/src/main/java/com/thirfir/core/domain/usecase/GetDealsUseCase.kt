package com.thirfir.core.domain.usecase

import android.util.Log
import com.thirfir.core.data.repository.DealRepository
import com.thirfir.core.model.Deal
import java.time.LocalDateTime
import javax.inject.Inject

// TODO 결과 취합 알고리즘
class GetDealsUseCase @Inject constructor(
    private val dealRepository: DealRepository
) {

    suspend operator fun invoke(): Result<List<Deal>> {
        val allDeals = dealRepository.getDeals(
            LocalDateTime.now().minusHours(GETTING_HOURS),
        )
        Log.d("GetDealsUseCase", "invoke: $allDeals")
        return allDeals
    }
}

private const val GETTING_HOURS = 24L
