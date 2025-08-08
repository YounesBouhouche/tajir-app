package com.ybcoding.tajir.settings.ui.routes.language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.ui.util.stateInVM
import com.ybcoding.tajir.core.util.models.Language
import com.ybcoding.tajir.settings.data.SettingsDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LanguageViewModel(
    val dataStore: SettingsDataStore
): ViewModel() {
    val language = dataStore.language.stateInVM(Language.SYSTEM, viewModelScope)

    fun saveLanguage(language: Language) {
        viewModelScope.launch(Dispatchers.IO) {
            dataStore.saveSettings(language = language.toString())
        }
    }
}