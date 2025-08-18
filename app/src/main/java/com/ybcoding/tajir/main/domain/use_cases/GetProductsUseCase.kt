package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.main.domain.ProductQueryType
import com.ybcoding.tajir.main.domain.models.ProductsRequest
import com.ybcoding.tajir.main.domain.repo.MainRepo

class GetProductsUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(category: ProductCategory?, type: ProductQueryType)
        = repository.getProducts(
        ProductsRequest(category?.id, type.name.lowercase())
        )
}