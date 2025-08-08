package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class AddToCartRequestItem(
    val product: Int,
    val variant: Int,
    val quantity: Int,
)