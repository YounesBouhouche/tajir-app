package com.ybcoding.tajir.main.ui

import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.ui.util.Resource

data class SearchState(
    val categories: List<ProductCategory> = emptyList(),
    val result: Resource<List<Product>> = Resource.Idle,
    val range: ClosedFloatingPointRange<Float>? = 0f..10000f,
)