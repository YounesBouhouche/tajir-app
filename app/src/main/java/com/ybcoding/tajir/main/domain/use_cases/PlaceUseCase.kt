package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.models.AddToCartRequest
import com.ybcoding.tajir.main.domain.repo.MainRepo

class PlaceUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(id: Int) = repository.place(id)
}