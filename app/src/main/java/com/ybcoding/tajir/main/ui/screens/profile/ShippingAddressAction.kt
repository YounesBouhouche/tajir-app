package com.ybcoding.tajir.main.ui.screens.profile

import com.ybcoding.tajir.core.domain.models.ShippingAddress

sealed interface ShippingAddressAction {
    data class SetAddress(val address: ShippingAddress): ShippingAddressAction
    data object ShowSuggestions: ShippingAddressAction
    data class SelectSuggestion(val index: Int?): ShippingAddressAction
    data object Confirm: ShippingAddressAction
    data object ShowSheet: ShippingAddressAction
    data object HideSheet: ShippingAddressAction
}