package com.ybcoding.tajir.main.ui

import com.ybcoding.tajir.core.domain.models.ProductCategory

sealed interface SearchAction {
    data class SetCategory(val category: ProductCategory) : SearchAction
    data class Search(val query: String) : SearchAction
}