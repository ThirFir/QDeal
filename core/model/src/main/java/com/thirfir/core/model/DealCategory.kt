package com.thirfir.core.model

import kotlinx.serialization.Serializable

@Serializable
enum class DealCategory {
    DIGITAL,
    GAME,
    FOOD,
    HOUSEHOLD,
    FASHION_BEAUTY,
    TRAVEL,
    OTHERS
}
