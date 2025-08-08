package com.ybcoding.tajir.main.ui

import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.ui.util.Resource

data class SearchState(
    val category: ProductCategory = ProductCategory.ALL,
    val result: Resource<List<Product>> = Resource.Idle
)