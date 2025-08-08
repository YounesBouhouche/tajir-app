package com.ybcoding.tajir.core.util

import android.content.Context
import android.text.format.DateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.*

/**
 * Converts LocalDateTime to string considering device's date format settings
 */
fun LocalDateTime.toDeviceFormattedString(context: Context): String {
    // Get device's date format pattern
    val dateFormat = DateFormat.getDateFormat(context)
    val timeFormat = DateFormat.getTimeFormat(context)

    // Convert LocalDateTime to formatted string using device locale
    val locale =
        context.resources.configuration.locales[0]

    // Use device's preferred date and time format
    val formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT)
        .withLocale(locale)

    return this.format(formatter)
}

/**
 * Converts LocalDateTime to string with custom format considering device locale
 */
fun LocalDateTime.toDeviceFormattedString(context: Context, style: DateTimeStyle): String {
    val locale =
        context.resources.configuration.locales[0]

    val formatter = when (style) {
        DateTimeStyle.SHORT -> DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT, FormatStyle.SHORT)
        DateTimeStyle.MEDIUM -> DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.MEDIUM)
        DateTimeStyle.LONG -> DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.MEDIUM)
        DateTimeStyle.FULL -> DateTimeFormatter.ofLocalizedDateTime(FormatStyle.FULL, FormatStyle.MEDIUM)
        DateTimeStyle.DATE_ONLY -> DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
        DateTimeStyle.TIME_ONLY -> DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT)
    }.withLocale(locale)

    return this.format(formatter)
}

/**
 * Converts LocalDateTime to Laravel API format (ISO 8601)
 */
fun LocalDateTime.toLaravelApiFormat(): String {
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
    return this.format(formatter)
}

/**
 * Converts LocalDateTime to string using device's 12/24 hour preference
 */
fun LocalDateTime.toDeviceTimeString(context: Context): String {
    val is24Hour = DateFormat.is24HourFormat(context)

    val formatter = if (is24Hour) {
        DateTimeFormatter.ofPattern("HH:mm")
    } else {
        DateTimeFormatter.ofPattern("h:mm a")
    }

    return this.format(formatter)
}

/**
 * Converts LocalDateTime to date string using device's date format
 */
fun LocalDateTime.toDeviceDateString(context: Context): String {
    val locale =
        context.resources.configuration.locales[0]

    val formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(locale)
    return this.format(formatter)
}

/**
 * Enum for different date/time formatting styles
 */
enum class DateTimeStyle {
    SHORT,      // 12/13/52 or 12/13/1952
    MEDIUM,     // Jan 12, 1952
    LONG,       // January 12, 1952
    FULL,       // Tuesday, April 12, 1952 AD or 1952년 4월 12일 화요일 (locale dependent)
    DATE_ONLY,  // Only date part
    TIME_ONLY   // Only time part
}
