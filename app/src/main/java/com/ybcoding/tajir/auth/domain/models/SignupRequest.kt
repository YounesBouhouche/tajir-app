package com.ybcoding.tajir.auth.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SignupRequest(
    val name: String,
    val email: String,
    val password: String,
    @SerialName("confirm-password")
    val confirmPassword: String,
)