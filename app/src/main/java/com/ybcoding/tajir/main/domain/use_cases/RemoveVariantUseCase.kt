package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.models.RemoveVariantsFromCartRequest
import com.ybcoding.tajir.main.domain.repo.MainRepo

class RemoveVariantUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(request: RemoveVariantsFromCartRequest) = repository.removeVariantsFromCart(request)
}