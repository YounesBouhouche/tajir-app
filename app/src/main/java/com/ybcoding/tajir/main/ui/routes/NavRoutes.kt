package com.ybcoding.tajir.main.ui.routes

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes {
    @Serializable
    data object Home : NavRoutes()
    @Serializable
    data object Search : NavRoutes()

    @Serializable
    data object Liked : NavRoutes()

    @Serializable
    data object Cart : NavRoutes()

    @Serializable
    data object Profile : NavRoutes()
    @Serializable
    data object ShippingAddresses : NavRoutes()
    @Serializable
    data object BillingAddresses : NavRoutes()
    @Serializable
    data object Orders : NavRoutes()

    @Serializable
    data class Order(val id: Int) : NavRoutes()
    @Serializable
    data object Ratings : NavRoutes()
    @Serializable
    data object History : NavRoutes()

    @Serializable
    data class Product(val id: Int) : NavRoutes()
}
