package com.ybcoding.tajir.core.util

import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.Variant
import java.time.LocalDateTime

/**
 * Checks if a discount is currently active based on price comparison and end date
 * @param originalPrice The original price of the item
 * @param discountedPrice The discounted price of the item (null if no discount)
 * @param discountEndDate The end date of the discount (null means discount is inactive)
 * @return true if discount is applied (discounted price exists, is lower, and discount hasn't expired)
 */
fun isDiscountActive(
    originalPrice: Float,
    discountedPrice: Float?,
    discountEndDate: LocalDateTime?
): Boolean {
    // If no discounted price is provided, no discount is active
    if (discountedPrice == null) {
        return false
    }

    // Check if there's actually a price reduction
    if (discountedPrice >= originalPrice) {
        return false
    }

    // If no end date is specified, discount is inactive
    if (discountEndDate == null) {
        return true
    }

    // Check if discount hasn't expired
    val now = LocalDateTime.now()
    return now.isBefore(discountEndDate) || now.isEqual(discountEndDate)
}

/**
 * Checks if a discount is currently active with string date input
 * @param originalPrice The original price of the item
 * @param discountedPrice The discounted price of the item (null if no discount)
 * @param discountEndDateString The end date of the discount as string from Laravel API
 * @return true if discount is applied (discounted price exists, is lower, and discount hasn't expired)
 */
fun isDiscountActive(
    originalPrice: Float,
    discountedPrice: Float?,
    discountEndDateString: String?
): Boolean {
    if (discountEndDateString.isNullOrBlank()) {
        return false // No end date means discount is inactive
    }

    val discountEndDate = discountEndDateString.toLocalDateTime()
    return isDiscountActive(originalPrice, discountedPrice, discountEndDate)
}

/**
 * Calculates discount percentage
 * @param originalPrice The original price
 * @param discountedPrice The discounted price (nullable)
 * @return The discount percentage (0-100), returns 0 if no discount
 */
fun calculateDiscountPercentage(originalPrice: Float, discountedPrice: Float?): Float {
    if (originalPrice <= 0 || discountedPrice == null || discountedPrice >= originalPrice) {
        return 0f
    }
    return ((originalPrice - discountedPrice) / originalPrice) * 100
}

/**
 * Gets the savings amount
 * @param originalPrice The original price
 * @param discountedPrice The discounted price (nullable)
 * @return The amount saved, returns 0 if no discount
 */
fun getSavingsAmount(originalPrice: Float, discountedPrice: Float?): Float {
    return if (discountedPrice != null && discountedPrice < originalPrice) {
        originalPrice - discountedPrice
    } else {
        0f
    }
}

fun Variant.getDiscountPercent(): Float {
    return calculateDiscountPercentage(this.price, this.promotedPrice)
}

fun Variant.isDiscountActive(): Boolean {
    return isDiscountActive(
        originalPrice = this.price,
        discountedPrice = this.promotedPrice,
        discountEndDate = this.promotedPriceEnd
    )
}

/**
 * Returns the best discounted price from all variants if any discount is active
 * @return The lowest discounted price among active discounts, null if no discount is active
 */
fun Product.getDiscountedPrice(): Float? {
    val activeDiscountedVariants = variants.filter { variant ->
        variant.isDiscountActive()
    }

    return if (activeDiscountedVariants.isNotEmpty()) {
        activeDiscountedVariants.minOfOrNull { it.promotedPrice!! }
    } else {
        null
    }
}

/**
 * Returns the best discount percentage from all variants if any discount is active
 * @return The highest discount percentage among active discounts, 0 if no discount is active
 */
fun Product.getDiscountPercent(): Float {
    val activeDiscountedVariants = variants.filter { variant ->
        variant.isDiscountActive()
    }

    return if (activeDiscountedVariants.isNotEmpty()) {
        activeDiscountedVariants.maxOfOrNull { variant ->
            calculateDiscountPercentage(variant.price, variant.promotedPrice)
        } ?: 0f
    } else {
        0f
    }
}

