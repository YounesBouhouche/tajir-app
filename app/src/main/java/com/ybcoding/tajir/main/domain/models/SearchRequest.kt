package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class SearchRequest(
    val query: String = "",
    val categories: List<Int> = emptyList(),
    val min: Float? = null,
    val max: Float? = null,
)