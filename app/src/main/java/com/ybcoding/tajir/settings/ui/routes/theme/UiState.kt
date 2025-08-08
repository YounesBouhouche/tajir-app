package com.ybcoding.tajir.settings.ui.routes.theme

import com.ybcoding.tajir.core.util.models.ColorScheme
import com.ybcoding.tajir.core.util.models.Theme

data class UiState(
    val themeDialog: Boolean = false,
    val colorDialog: Boolean = false,
    val selectedTheme: Theme = Theme.SYSTEM,
    val selectedColor: ColorScheme = ColorScheme.BLUE,
)
