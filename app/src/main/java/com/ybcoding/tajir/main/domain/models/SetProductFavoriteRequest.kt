package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class SetProductFavoriteRequest(
    val id: Int,
    val favorite: Boolean
)
