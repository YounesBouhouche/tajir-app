package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.time.LocalDateTime

@Serializable
data class Variant(
    val id: Int,
    val name: String,
    val quantity: Int,
    val price: Float,
    @SerialName("promoted_price")
    val promotedPrice: Float? = null,
    @SerialName("promoted_price_end")
    @Contextual
    val promotedPriceEnd: LocalDateTime? = null,
)