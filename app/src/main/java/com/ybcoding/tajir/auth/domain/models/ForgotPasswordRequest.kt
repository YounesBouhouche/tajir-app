package com.ybcoding.tajir.auth.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ForgotPasswordRequest(
    val email: String,
)