package com.ybcoding.tajir.settings.ui.util

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import com.materialkolor.ktx.harmonize
import org.koin.compose.koinInject
import com.ybcoding.tajir.R
import com.ybcoding.tajir.settings.data.SettingsDataStore
import com.ybcoding.tajir.settings.ui.routes.about.AboutActivity
import com.ybcoding.tajir.settings.ui.routes.language.LanguageActivity
import com.ybcoding.tajir.settings.ui.routes.theme.ThemeActivity
import com.ybcoding.tajir.core.ui.theme.BlueColors
import com.ybcoding.tajir.core.ui.theme.GreenColors
import com.ybcoding.tajir.core.ui.theme.PurpleColors
import com.ybcoding.tajir.core.ui.theme.RedColors

data class Category(
    val name: Int? = null,
    val items: List<SettingData>,
    val iconTint: Color = Color.Unspecified,
    val iconBackground: Color = Color.Unspecified,
)

object Settings {
    val general = listOf(
        SettingData(
            headline = R.string.language,
            supporting = R.string.language_desc,
            icon = Icons.Default.Language,
            large = true
        ) {
            it.startActivity<LanguageActivity>()
        }
    )
    val appearance = listOf(
        SettingData(
            headline = R.string.theme,
            supporting = R.string.theme_desc,
            icon = Icons.Default.Palette,
            large = true
        ) {
            it.startActivity<ThemeActivity>()
        },
    )
    val about = listOf(
        SettingData(
            headline = R.string.about,
            supporting = R.string.about_desc,
            icon = Icons.Default.Info,
            large = true
        ) {
            it.startActivity<AboutActivity>()
        }
    )
    private val blueColors: ColorScheme
        @Composable get() {
            val dataStore = koinInject<SettingsDataStore>()
            val isDark by dataStore.isDark().collectAsState(initial = false)
            return if (isDark) BlueColors.darkScheme else BlueColors.lightScheme
        }
    private val greenColors: ColorScheme
        @Composable get() {
            val dataStore = koinInject<SettingsDataStore>()
            val isDark by dataStore.isDark().collectAsState(initial = false)
            return if (isDark) GreenColors.darkScheme else GreenColors.lightScheme
        }
    private val redColors: ColorScheme
        @Composable get() {
            val dataStore = koinInject<SettingsDataStore>()
            val isDark by dataStore.isDark().collectAsState(initial = false)
            return if (isDark) RedColors.darkScheme else RedColors.lightScheme
        }
    private val purpleColors: ColorScheme
        @Composable get() {
            val dataStore = koinInject<SettingsDataStore>()
            val isDark by dataStore.isDark().collectAsState(initial = false)
            return if (isDark) PurpleColors.darkScheme else PurpleColors.lightScheme
        }
    val categories
    @Composable get() = listOf(
        Category(
            items = appearance,
            iconTint = greenColors.primary.harmonizeWithPrimary(),
            iconBackground = greenColors.primaryContainer.harmonizeWithPrimaryContainer()
            ),
        Category(
            items = general,
            iconTint = blueColors.primary.harmonizeWithPrimary(),
            iconBackground = blueColors.primaryContainer.harmonizeWithPrimaryContainer()
        ),
        Category(
            items = about,
            iconTint = purpleColors.primary.harmonizeWithPrimary(),
            iconBackground = purpleColors.primaryContainer.harmonizeWithPrimaryContainer()
        )
    )
}

@Composable
fun Color.harmonizeWithPrimary() = harmonize(MaterialTheme.colorScheme.primary)

@Composable
fun Color.harmonizeWithPrimaryContainer() = harmonize(MaterialTheme.colorScheme.primaryContainer)

inline fun <reified T : Activity> Context.startActivity() =
    startActivity(Intent(this, T::class.java))
