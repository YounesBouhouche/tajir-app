package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class RemoveProductFromCartRequest(
    val items: List<Int>
)
