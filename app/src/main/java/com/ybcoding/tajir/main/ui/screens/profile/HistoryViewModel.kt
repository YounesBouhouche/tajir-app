package com.ybcoding.tajir.main.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.RatingWithProduct
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.domain.use_cases.GetHistoryUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetRatingsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HistoryViewModel(
    val getHistory: GetHistoryUseCase
): ViewModel() {
    private val _state = MutableStateFlow<Resource<List<Product>>>(Resource.Idle)
    val state = _state.asStateFlow()

    fun onAction(action: RatingsAction) {
        when(action) {
            RatingsAction.Refresh -> {
                _state.value = Resource.Loading
                viewModelScope.launch(Dispatchers.IO) {
                    getHistory().onSuccess {
                        _state.value = Resource.Success(it)
                    }.onError {
                        _state.value = Resource.Error(it.messageRes)
                    }
                }
            }
        }
    }

    init {
        onAction(RatingsAction.Refresh)
    }
}