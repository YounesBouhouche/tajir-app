package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Rating(
    val id: Int,
    val rate: Float,
    val note: String? = null,
    val product: Int = 0,
)
