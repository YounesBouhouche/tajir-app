package com.ybcoding.tajir.core.ui.util

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ybcoding.tajir.core.util.models.Theme
import com.ybcoding.tajir.settings.data.SettingsDataStore
import kotlinx.coroutines.flow.map
import org.koin.compose.koinInject


@Composable
fun isDark(): State<Boolean> {
    val datastore = koinInject<SettingsDataStore>()
    val isSystemDark = isSystemInDarkTheme()
    return datastore.theme.map {
        when (it) {
            Theme.DARK -> true
            Theme.LIGHT -> false
            else -> isSystemDark
        }
    }.collectAsStateWithLifecycle(false)
}
