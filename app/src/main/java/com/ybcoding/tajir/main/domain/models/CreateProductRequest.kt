package com.ybcoding.tajir.main.domain.models

import com.ybcoding.tajir.core.domain.models.Variant
import kotlinx.serialization.Serializable

@Serializable
data class CreateProductRequest(
    val name: String,
    val description: String,
    val variants: List<Variant>
)
