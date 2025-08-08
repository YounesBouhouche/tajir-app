package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.time.LocalDateTime

@Serializable
data class Order(
    val id: Int,
    val barcode: String,
    val subtotal: Float,
    val shipping: Float?,
    val discount: Float?,
    val total: Float,
    val placed: Boolean,
    @SerialName("shipping_address")
    val shippingAddress: ShippingAddress?,
    val products: List<CartProduct>,
    @Contextual
    val date: LocalDateTime,
    val status: OrderStatus = OrderStatus.REQUESTED,
) {
    fun getTitle(): String = "Order #$id • ${products.size} items"
}