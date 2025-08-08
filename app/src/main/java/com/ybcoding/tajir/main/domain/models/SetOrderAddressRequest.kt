package com.ybcoding.tajir.main.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class SetOrderAddressRequest(
    val order: Int,
    val address: Int
)
