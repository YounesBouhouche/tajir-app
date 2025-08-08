package com.ybcoding.tajir.auth.domain.use_cases

import com.ybcoding.tajir.auth.domain.models.SignupRequest
import com.ybcoding.tajir.auth.domain.repo.AuthRepo
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.Error
import com.ybcoding.tajir.core.domain.util.Result

class SignupUseCase(val repository: AuthRepo) {
    suspend operator fun invoke(request: SignupRequest): Result<User, Error> =
        repository.register(request)
}