package com.ybcoding.tajir.auth.domain.use_cases

import com.ybcoding.tajir.auth.domain.models.LoginRequest
import com.ybcoding.tajir.auth.domain.repo.AuthRepo
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.Error
import com.ybcoding.tajir.core.domain.util.Result

class LoginUseCase(val repository: AuthRepo) {
    suspend operator fun invoke(request: LoginRequest): Result<User, Error> =
        repository.login(request)
}