package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class AddToCartRequest(
    val items: List<AddToCartRequestItem>
)
