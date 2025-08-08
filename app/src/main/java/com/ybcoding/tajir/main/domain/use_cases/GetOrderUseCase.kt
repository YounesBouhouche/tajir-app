package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.repo.MainRepo

class GetOrderUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(id: Int) = repository.getOrder(id)
}