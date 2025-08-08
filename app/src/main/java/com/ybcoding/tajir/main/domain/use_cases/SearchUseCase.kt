package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.models.SearchRequest
import com.ybcoding.tajir.main.domain.repo.MainRepo

class SearchUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(request: SearchRequest) = repository.search(request)
}