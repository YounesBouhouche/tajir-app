package com.ybcoding.tajir.main.ui

import com.ybcoding.tajir.main.ui.screens.cart.CartRoutePage

data class CartUiState(
    val currentPage: CartRoutePage = CartRoutePage.Cart,
    val loading: Boolean = false,
    val loadingVariant: Int? = null,
    val addressSheetVisible: Boolean = false,
    val addressLoading: Boolean = false
)
