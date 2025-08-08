package com.ybcoding.tajir.settings.ui.routes.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.ui.util.stateInVM
import com.ybcoding.tajir.core.util.models.ColorScheme
import com.ybcoding.tajir.core.util.models.Theme
import com.ybcoding.tajir.settings.data.SettingsDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ThemeViewModel(val dataStore: SettingsDataStore): ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.stateInVM(UiState(), viewModelScope)

    val theme = dataStore.theme.onEach { theme ->
        _uiState.update {
            it.copy(selectedTheme = theme)
        }
    }.stateInVM(Theme.SYSTEM, viewModelScope)
    val dynamicColors = dataStore.dynamicColors.stateInVM(false, viewModelScope)
    val colorTheme = dataStore.colorTheme.stateInVM(ColorScheme.GREEN, viewModelScope)
    val extraDark = dataStore.extraDark.stateInVM(false, viewModelScope)

    fun update(callback: UiState.() -> UiState) {
        _uiState.value = _uiState.value.callback()
    }

    fun saveSettings(
        theme: Theme? = null,
        dynamic: Boolean? = null,
        color: ColorScheme? = null,
        extraDark: Boolean? = null
    ) {
        viewModelScope.launch {
            dataStore.saveSettings(theme?.toString(), color?.toString(), dynamic, extraDark)
        }
    }
}