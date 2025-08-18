package com.ybcoding.tajir.main.ui

import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.ui.models.UiVariant
import com.ybcoding.tajir.main.ui.screens.cart.CartRoutePage

data class UiState(
    val isLoading: Boolean = false,
    val newest: Resource<List<Product>> = Resource.Idle,
    val recommended: Resource<List<Product>> = Resource.Idle,
    val popular: Resource<List<Product>> = Resource.Idle,
    val categories: List<ProductCategory> = emptyList(),
    val category: ProductCategory? = null,
    val selectedVariants: List<UiVariant> = emptyList(),
    val userImageLoading: Boolean = false,
)
