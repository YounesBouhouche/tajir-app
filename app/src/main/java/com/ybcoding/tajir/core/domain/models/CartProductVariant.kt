package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
class CartProductVariant(
    val id: Int,
    val name: String = "",
    val price: Float = 0f,
    val quantity: Int
)