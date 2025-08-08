package com.ybcoding.tajir.main.ui

import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.main.ui.models.UiVariant

sealed interface CartAction {
    data class AddToCart(val id: Int, val variants: List<UiVariant>): CartAction
    data class RemoveVariants(val items: List<Int>): CartAction
    data class EditVariant(val id: Int, val quantity: Int): CartAction
    data object ShowAddressSheet: CartAction
    data object HideAddressSheet: CartAction
    data class SetAddress(val address: ShippingAddress): CartAction
    data object Checkout: CartAction
    data object Place: CartAction
    data object Finish: CartAction
}