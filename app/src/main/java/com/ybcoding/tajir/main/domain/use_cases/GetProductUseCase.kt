package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.repo.MainRepo

class GetProductUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(id: Int) = repository.getProduct(id)
}