package com.ybcoding.tajir.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.kmpalette.color
import com.kmpalette.palette.graphics.Palette
import com.materialkolor.DynamicMaterialExpressiveTheme
import com.materialkolor.contrast.Contrast
import com.materialkolor.dynamicColorScheme
import com.materialkolor.rememberDynamicColorScheme
import com.materialkolor.rememberDynamicMaterialThemeState
import com.ybcoding.tajir.core.util.models.ColorScheme
import com.ybcoding.tajir.core.util.models.Theme
import com.ybcoding.tajir.settings.data.SettingsDataStore

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun AppTheme(
    primary: Color? = null,
    secondary: Color? = null,
    tertiary: Color? = null,
    content: @Composable() () -> Unit,
) {
    val datastore = SettingsDataStore(LocalContext.current)
    val theme by datastore.theme.collectAsState(initial = Theme.SYSTEM)
    val extraDark by datastore.extraDark.collectAsState(initial = false)
    val isDark =
        when (theme) {
            Theme.SYSTEM -> isSystemInDarkTheme()
            Theme.LIGHT -> false
            Theme.DARK -> true
        }
    val colorTheme by datastore.colorTheme.collectAsState(initial = ColorScheme.BLUE)
    val dynamicColor = datastore.dynamicColors.collectAsState(initial = false).value && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val colorScheme =
        when {
            primary != null ->
                rememberDynamicColorScheme(
                    primary = primary,
                    secondary = secondary,
                    tertiary = tertiary,
                    isDark =  isDark,
                    isAmoled = extraDark
                )
            dynamicColor -> {
                val scheme =
                    if (isDark) dynamicDarkColorScheme(LocalContext.current)
                    else dynamicLightColorScheme(LocalContext.current)
                dynamicColorScheme(
                    primary = scheme.primary,
                    secondary = scheme.secondary,
                    tertiary = scheme.tertiary,
                    error = scheme.error,
                    isDark = isDark,
                    isAmoled = extraDark
                )
            }
            isDark -> colorTheme.darkScheme
            else -> colorTheme.lightScheme
        }
//    DynamicMaterialExpressiveTheme(
//        motionScheme = MotionScheme.expressive(),
//        primary = colorScheme.primary,
//        secondary = colorScheme.secondary,
//        tertiary = colorScheme.tertiary,
//        error = colorScheme.error,
//        animate = true,
//        isDark = isDark,
//        isAmoled = extraDark,
//        typography = rubikTypography(MaterialTheme.typography),
//        content = content,
//    )
    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        motionScheme = MotionScheme.expressive(),
        typography = rubikTypography(MaterialTheme.typography),
        content = content
    )
}


@Composable
internal fun AppTheme(
    palette: Palette? = null,
    content: @Composable() () -> Unit,
) = AppTheme(
    palette?.vibrantSwatch?.color ?: palette?.dominantSwatch?.color,
    palette?.dominantSwatch?.color,
    palette?.mutedSwatch?.color,
    content
)