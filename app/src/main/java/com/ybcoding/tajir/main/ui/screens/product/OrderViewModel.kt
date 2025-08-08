package com.ybcoding.tajir.main.ui.screens.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.domain.models.Order
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.domain.use_cases.AddToHistoryUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetOrderUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetProductUseCase
import com.ybcoding.tajir.main.domain.use_cases.SetProductFavoriteUseCase
import com.ybcoding.tajir.main.ui.models.UiVariant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

class OrderViewModel(private val getOrderUseCase: GetOrderUseCase): ViewModel() {
    private val _order = MutableStateFlow<Resource<Order>>(Resource.Idle)
    val order = _order.asStateFlow()

    fun getOrder(id: Int) {
        _order.value = Resource.Loading
        viewModelScope.launch(Dispatchers.IO) {
            getOrderUseCase(id).onSuccess {
                _order.value = Resource.Success(it)
            }.onError {
                _order.value = Resource.Error(it.messageRes)
            }
        }
    }
}
