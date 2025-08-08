package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Cart(
    @SerialName("total_price")
    val totalPrice: Int = 0,
    val products: List<CartProduct> = emptyList()
)