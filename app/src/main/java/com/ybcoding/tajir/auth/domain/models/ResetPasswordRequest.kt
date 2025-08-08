package com.ybcoding.tajir.auth.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ResetPasswordRequest(
    val password: String,
    @SerialName("confirm-password")
    val confirmPassword: String,
)