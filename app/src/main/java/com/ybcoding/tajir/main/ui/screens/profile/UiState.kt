package com.ybcoding.tajir.main.ui.screens.profile

import com.ybcoding.tajir.core.domain.models.ShippingAddress

data class UiState(
    val visible: Boolean = false,
    val address: ShippingAddress = ShippingAddress(),
    val suggestions: List<ShippingAddress> = emptyList(),
    val suggestionsLoading: Boolean = false,
    val loading: Boolean = false,
)
