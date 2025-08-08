package com.ybcoding.tajir.core.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val quantity: Int,
    @SerialName("min_price")
    val minPrice: Float,
    @SerialName("max_price")
    val maxPrice: Float,
    val category: ProductCategory? = null,
    @SerialName("product_images")
    val images: List<ProductImage>,
    val variants: List<Variant>,
    @SerialName("is_favorite")
    val isFavourite: Boolean = false,
    val rating: Float? = null,
    val ratings: List<Rating>
)