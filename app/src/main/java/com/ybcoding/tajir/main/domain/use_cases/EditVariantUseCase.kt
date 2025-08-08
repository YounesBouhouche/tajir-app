package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.models.AddToCartRequest
import com.ybcoding.tajir.main.domain.models.EditCartVariantRequest
import com.ybcoding.tajir.main.domain.repo.MainRepo

class EditVariantUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(request: EditCartVariantRequest) = repository.editCartVariant(request)
}