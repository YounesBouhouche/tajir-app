package com.ybcoding.tajir.auth.data

import com.ybcoding.tajir.auth.domain.models.ForgotPasswordRequest
import com.ybcoding.tajir.auth.domain.models.LoginRequest
import com.ybcoding.tajir.auth.domain.models.SignupRequest
import com.ybcoding.tajir.auth.domain.repo.AuthRepo
import com.ybcoding.tajir.core.data.networking.ApiCall
import com.ybcoding.tajir.core.domain.models.Response
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.Error
import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result
import com.ybcoding.tajir.core.domain.util.map
import com.ybcoding.tajir.core.util.AccountManager
import com.ybcoding.tajir.core.util.Routes

class AuthRepoImpl(
    val apiCall: ApiCall,
    val accountManager: AccountManager
): AuthRepo {
    override suspend fun authenticate(): Result<User, NetworkError> =
        apiCall<Response<User>>(Routes.USER).map {
            accountManager.update(it.data)
            it.data
        }

    override suspend fun login(request: LoginRequest): Result<User, NetworkError> =
        apiCall<Response<User>>(Routes.LOGIN, body = request).map {
            accountManager.update(it.data)
            it.data
        }

    override suspend fun register(request: SignupRequest): Result<User, NetworkError> =
        apiCall<Response<User>>(Routes.SIGNUP, body = request).map {
            accountManager.update(it.data)
            it.data
        }

    override suspend fun resetPassword(request: ForgotPasswordRequest): Result<Unit, NetworkError> =
        apiCall<Response<Unit>>(Routes.PASSWORD_FORGOT, body = request).map { it.data }

    override suspend fun logout(): Result<Unit, NetworkError> {
        TODO("Not yet implemented")
    }
}