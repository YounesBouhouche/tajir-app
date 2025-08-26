package com.ybcoding.tajir.core.ui.theme

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.ybcoding.tajir.R

@OptIn(ExperimentalTextApi::class)
fun getFontsList(resId: Int)
    = listOf(
    Font(
        resId = resId,
        weight = FontWeight.Thin,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.Thin, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.ExtraLight,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.ExtraLight, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.Light,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.Light, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.Normal,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.Normal, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.Medium,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.Medium, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.SemiBold,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.SemiBold, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.Bold,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.Bold, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.ExtraBold,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.ExtraBold, FontStyle.Normal)
    ),
    Font(
        resId = resId,
        weight = FontWeight.Black,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(FontWeight.Black, FontStyle.Normal)
    )
)

@OptIn(ExperimentalTextApi::class)
fun variableFontTypography(resId: Int, italicResId: Int? = null)
    = FontFamily(
    getFontsList(resId) + (italicResId?.let { getFontsList(resId) } ?: emptyList())
    )


@OptIn(ExperimentalTextApi::class)
val RobotoFlex = variableFontTypography(R.font.robotoflex)

@OptIn(ExperimentalTextApi::class)
val RobotoSerif = variableFontTypography(R.font.robotoserif, R.font.robotoserif_italic)

@OptIn(ExperimentalTextApi::class)
val RobotoMono = variableFontTypography(R.font.robotomono, R.font.robotomono_italic)
