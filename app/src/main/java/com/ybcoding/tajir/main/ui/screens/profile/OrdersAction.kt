package com.ybcoding.tajir.main.ui.screens.profile


sealed interface OrdersAction {
    data object Refresh: OrdersAction
}