package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.repo.MainRepo

class GetRatingsUseCase(val repository: MainRepo) {
    suspend operator fun invoke() = repository.getRatings()
}