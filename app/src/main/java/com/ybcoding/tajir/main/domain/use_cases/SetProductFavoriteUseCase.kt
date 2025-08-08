package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.main.domain.models.SetProductFavoriteRequest
import com.ybcoding.tajir.main.domain.repo.MainRepo

class SetProductFavoriteUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(id: Int, favorite: Boolean)
        = repository.setProductFavorite(SetProductFavoriteRequest(id, favorite))
}