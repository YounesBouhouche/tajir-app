package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class SearchRequest(
    val query: String = "",
    val category: String = "ALL",
)