package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Int = 0,
    val name: String = "",
    val email: String = "",
    val cart: Cart? = null,
    val orders: List<Order> = emptyList(),
    val products: List<Product> = emptyList(),
    @SerialName("shipping_addresses")
    val shippingAddresses: List<ShippingAddress> = emptyList(),
    val image: String? = null,
    val ratings: List<Rating> = emptyList(),
)