package com.ybcoding.tajir.main.ui

import android.net.Uri
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.main.domain.ProductQueryType
import com.ybcoding.tajir.main.ui.models.UiVariant

sealed interface Action {
    data class Refresh(val types: List<ProductQueryType> = listOf(ProductQueryType.NEWEST, ProductQueryType.POPULAR)): Action
    data object RefreshFavorites: Action
    data object RefreshCategories: Action
    data object Logout: Action
    data class SelectCategory(val category: ProductCategory?): Action
    data class SelectVariants(val variants: List<UiVariant>): Action

    data class SetUserImage(val image: Uri): Action
}