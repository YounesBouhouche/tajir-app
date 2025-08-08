package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class RemoveVariantsFromCartRequest(
    val items: List<Int>
)