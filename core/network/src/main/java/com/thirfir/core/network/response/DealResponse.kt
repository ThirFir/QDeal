package com.thirfir.core.network.response

import java.time.LocalDateTime

data class DealResponse(
    val id: Int,
    val title: String,
    val category: String,
    val price: Int,
    val deliveryCharge: Int,
    val shop: String,
    val link: String,
    val imageUrl: String,
    val uploadedAt: LocalDateTime
)
