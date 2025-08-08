package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ProductImage(
    val id: Int,
    val url: String,
    val order: Int,
)