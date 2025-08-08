package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.main.domain.ProductQueryType
import com.ybcoding.tajir.main.domain.repo.MainRepo

class GetProductsUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(category: ProductCategory, type: ProductQueryType)
        = repository.getProducts(category.name, type.name.lowercase())
}