package com.ybcoding.tajir.core.util.encryption

import kotlinx.serialization.Serializable

@Serializable
data class ApiData(
    val token: String? = null,
)
