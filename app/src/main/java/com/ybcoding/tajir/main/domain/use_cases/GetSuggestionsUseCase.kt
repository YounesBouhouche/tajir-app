package com.ybcoding.tajir.main.domain.use_cases

class GetSuggestionsUseCase(val repository: MapboxRepo) {
    suspend operator fun invoke(query: String) = repository.getSuggestions(query)
}