package com.ybcoding.tajir.core.util.models

import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.theme.BlueColors
import com.ybcoding.tajir.core.ui.theme.GreenColors
import com.ybcoding.tajir.core.ui.theme.OrangeColors
import com.ybcoding.tajir.core.ui.theme.PurpleColors
import com.ybcoding.tajir.core.ui.theme.RedColors

enum class ColorScheme(
    val label: Int,
    val lightScheme: androidx.compose.material3.ColorScheme,
    val darkScheme: androidx.compose.material3.ColorScheme
) {
    GREEN(R.string.green, GreenColors.lightScheme, GreenColors.darkScheme),
    BLUE(R.string.blue, BlueColors.lightScheme, BlueColors.darkScheme),
    RED(R.string.red, RedColors.lightScheme, RedColors.darkScheme),
    ORANGE(R.string.orange, OrangeColors.lightScheme, OrangeColors.darkScheme),
    PURPLE(R.string.purple, PurpleColors.lightScheme, PurpleColors.darkScheme);

    companion object {
        fun fromString(value: String): ColorScheme =
            entries.find { it.name.equals(value, ignoreCase = true) } ?: BLUE
    }
}