package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class CartProduct(
    val id: Int,
    val product: Product,
    val variants: List<CartProductVariant>,
    val price: Float = 0f,
)
