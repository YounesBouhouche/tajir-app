package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ImageUpdateRequest(
    val image: String,
)