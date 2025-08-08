package com.ybcoding.tajir.auth.domain.use_cases

import android.net.Network
import com.ybcoding.tajir.auth.domain.repo.AuthRepo
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.Error
import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result

class AuthenticateUseCase(val repository: AuthRepo) {
    suspend operator fun invoke(): Result<User, NetworkError> = repository.authenticate()
}