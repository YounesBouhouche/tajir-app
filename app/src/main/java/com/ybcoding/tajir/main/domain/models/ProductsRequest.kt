package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ProductsRequest(
    val category: Int? = null,
    val type: String
)
