package com.thirfir.qdeal.navigation.route

import androidx.navigation3.runtime.NavKey
import com.thirfir.core.model.Deal as DealModel
import kotlinx.serialization.Serializable

@Serializable
sealed interface DealRoute : NavKey {

    @Serializable
    data object Deals : DealRoute

    @Serializable
    data class Deal(
        val deal: DealModel
    ) : DealRoute
}
