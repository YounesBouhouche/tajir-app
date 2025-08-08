package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ShippingAddress(
    val id: Int = 0,
    @SerialName("street_address")
    val streetAddress: String = "",
    val city: String = "",
    val state: String = "",
    val country: String = "",
    @SerialName("zip_code")
    val zipCode: String = "",
) {
    override fun toString(): String {
        return "$streetAddress, $city, $state $zipCode, $country"
    }
}