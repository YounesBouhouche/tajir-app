package com.ybcoding.tajir.auth.domain.use_cases

import com.ybcoding.tajir.auth.domain.models.ForgotPasswordRequest
import com.ybcoding.tajir.auth.domain.repo.AuthRepo
import com.ybcoding.tajir.core.domain.util.Error
import com.ybcoding.tajir.core.domain.util.Result

class ResetPasswordUseCase(val repo: AuthRepo) {
    suspend operator fun invoke(request: ForgotPasswordRequest): Result<Unit, Error> {
        return repo.resetPassword(request)
    }
}