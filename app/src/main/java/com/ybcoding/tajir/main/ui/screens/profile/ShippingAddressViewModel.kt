package com.ybcoding.tajir.main.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.domain.util.onSuccess
import com.ybcoding.tajir.core.util.AccountManager
import com.ybcoding.tajir.main.domain.use_cases.AddAddressUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetSuggestionsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ShippingAddressViewModel(
    val getSuggestions: GetSuggestionsUseCase,
    val addAddress: AddAddressUseCase,
    val accountManager: AccountManager
): ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    fun onAction(action: ShippingAddressAction) {
        when(action) {
            ShippingAddressAction.Confirm -> {
                _uiState.update {
                    it.copy(loading = true)
                }
                viewModelScope.launch(Dispatchers.IO) {
                    addAddress(_uiState.value.address)
                        .onSuccess {
                            _uiState.update { state ->
                                state.copy(visible = false)
                            }
                            accountManager.update(it)
                        }
                        _uiState.update {
                            it.copy(loading = false)
                        }
                }
            }
            ShippingAddressAction.HideSheet -> {
                _uiState.update {
                    it.copy(visible = false)
                }
            }
            is ShippingAddressAction.SelectSuggestion -> {
                _uiState.update {
                    it.copy(
                        address = action.index?.let { i -> it.suggestions[i] } ?: it.address,
                        suggestions = emptyList()
                    )
                }
            }
            is ShippingAddressAction.SetAddress -> {
                _uiState.update {
                    it.copy(address = action.address)
                }
            }
            ShippingAddressAction.ShowSheet -> {
                _uiState.update {
                    it.copy(visible = true)
                }
            }
            ShippingAddressAction.ShowSuggestions -> {
                if (_uiState.value.address.streetAddress.isBlank()) {
                    _uiState.update {
                        it.copy(suggestions = emptyList())
                    }
                    return
                }
                _uiState.update {
                    it.copy(suggestionsLoading = true)
                }
                viewModelScope.launch(Dispatchers.IO) {
                    getSuggestions(_uiState.value.address.streetAddress)
                        .onSuccess { result ->
                            _uiState.update {
                                it.copy(suggestions = result)
                            }
                        }
                    _uiState.update {
                        it.copy(suggestionsLoading = false)
                    }
                }
            }
        }
    }
}