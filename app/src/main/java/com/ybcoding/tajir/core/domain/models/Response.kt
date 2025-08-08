package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Response<D>(
    val success: Boolean,
    val data: D,
    val message: String,
    val extra: Map<String, String> = emptyMap()
)