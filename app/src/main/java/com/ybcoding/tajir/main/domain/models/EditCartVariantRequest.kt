package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class EditCartVariantRequest(
    val variant: Int,
    val quantity: Int
)