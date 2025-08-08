package com.ybcoding.tajir.core.util

import java.text.NumberFormat
import java.util.*

/**
 * Formats a float number as Algerian Dinar (DZD) currency using current system locale
 * @return Formatted string in DZD currency format
 */
fun Float.formatAsDZD(): String {
    val currentLanguage = Locale.getDefault().language

    val locale = Locale.Builder()
        .setLanguage(currentLanguage)
        .setRegion("DZ")
        .build()
    val numberFormat = NumberFormat.getCurrencyInstance(locale)

    // If the system doesn't support DZD currency, format manually
    return try {
        numberFormat.format(this.toDouble())
    } catch (_: Exception) {
        // Fallback to manual formatting
        val formattedNumber = String.format(locale, "%.2f", this)
        "$formattedNumber DZD"
    }
}
