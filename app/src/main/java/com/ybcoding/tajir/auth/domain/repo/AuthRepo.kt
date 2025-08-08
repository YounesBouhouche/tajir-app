package com.ybcoding.tajir.auth.domain.repo

import com.ybcoding.tajir.auth.domain.models.ForgotPasswordRequest
import com.ybcoding.tajir.auth.domain.models.LoginRequest
import com.ybcoding.tajir.auth.domain.models.SignupRequest
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.Error
import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result

interface AuthRepo {
    suspend fun authenticate(): Result<User, NetworkError>
    suspend fun login(request: LoginRequest): Result<User, NetworkError>

    suspend fun register(request: SignupRequest): Result<User, NetworkError>

    suspend fun resetPassword(request: ForgotPasswordRequest): Result<Unit, NetworkError>
    suspend fun logout(): Result<Unit, NetworkError>
}