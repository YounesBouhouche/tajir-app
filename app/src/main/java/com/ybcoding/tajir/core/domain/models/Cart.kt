package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Cart(
    @SerialName("total_price")
    val totalPrice: Float = 0f,
    val products: List<CartProduct> = emptyList()
)