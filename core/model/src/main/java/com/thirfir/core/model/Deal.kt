package com.thirfir.core.model

import java.time.LocalDateTime
import kotlinx.serialization.Serializable

@Serializable
data class Deal(
    val id: Int,
    val title: String,
    val category: DealCategory,
    val price: Int,
    val deliveryCharge: Int,
    val shop: String,
    val link: String,
    val imageUrl: String,
    @Serializable(with = LocalDateTimeSerializer::class)
    val uploadedAt: LocalDateTime
)
