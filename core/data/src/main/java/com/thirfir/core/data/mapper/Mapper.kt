package com.thirfir.core.data.mapper

import com.thirfir.core.common.toLocalDateTime
import com.thirfir.core.model.Deal
import com.thirfir.core.model.DealCategory
import com.thirfir.core.network.response.DealResponse

internal fun DealResponse.toDeal() = Deal(
    id = id,
    title = title,
    category = DealCategory.OTHERS,
    price = price,
    deliveryCharge = deliveryCharge,
    shop = shop,
    link = link,
    imageUrl = imageUrl,
    uploadedAt = uploadedAt.value.toLocalDateTime()
)