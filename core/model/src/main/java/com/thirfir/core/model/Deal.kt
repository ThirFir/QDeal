package com.thirfir.core.model

import java.time.LocalDateTime

data class Deal(
    val id: Int,
    val title: String,
    val category: DealCategory,
    val price: Int,
    val deliveryCharge: Int,
    val shop: String,
    val link: String,
    val imageUrl: String,
    val uploadedAt: LocalDateTime
)