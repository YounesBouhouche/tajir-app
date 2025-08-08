package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class RatingWithProduct(
    val id: Int,
    val rate: Float,
    val note: String? = null,
    val product: Product,
)
