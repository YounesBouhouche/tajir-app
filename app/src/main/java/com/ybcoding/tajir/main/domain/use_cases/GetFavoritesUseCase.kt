package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.repo.MainRepo

class GetFavoritesUseCase(private val repository: MainRepo) {
    suspend operator fun invoke() = repository.getFavorites()
}