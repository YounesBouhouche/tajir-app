package com.ybcoding.tajir.main.ui

import com.ybcoding.tajir.core.domain.models.ProductCategory

sealed interface SearchAction {
    data class SetCategories(val categories: List<ProductCategory>) : SearchAction
    data class SetRange(val range: ClosedFloatingPointRange<Float>) : SearchAction
    data class Search(val query: String) : SearchAction
}