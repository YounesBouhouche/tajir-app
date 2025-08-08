package com.ybcoding.tajir.main.ui.screens.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.domain.use_cases.AddToHistoryUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetProductUseCase
import com.ybcoding.tajir.main.domain.use_cases.SetProductFavoriteUseCase
import com.ybcoding.tajir.main.ui.models.UiVariant
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

class ProductViewModel(
    private val getProductUseCase: GetProductUseCase,
    private val addToHistoryUseCase: AddToHistoryUseCase,
    private val setFavoriteUseCase: SetProductFavoriteUseCase,
): ViewModel() {
    private val _product = MutableStateFlow<Resource<Product>>(Resource.Loading)
    val product = _product.asStateFlow()

    private val _isFavoriteLoading = MutableStateFlow(false)
    val isFavoriteLoading = _isFavoriteLoading.asStateFlow()

    private val _selectedVariants = MutableStateFlow(emptyList<UiVariant>())
    val selectedVariants = _selectedVariants.asStateFlow()

    fun selectVariants(variants: List<UiVariant>) {
        _selectedVariants.value = variants
    }

    fun setFavorite(productId: Int, isFavorite: Boolean) {
        _isFavoriteLoading.value = true
        viewModelScope.launch(Dispatchers.IO) {
            setFavoriteUseCase(productId, isFavorite).onSuccess {
                _product.value = Resource.Success(it)
                Timber.d("ProductViewModel: setFavorite: $it")
            }
            _isFavoriteLoading.value = false
        }
    }

    fun getProduct(id: Int) {
        _product.value = Resource.Loading
        viewModelScope.launch(Dispatchers.IO) {
            getProductUseCase(id).onSuccess {
                _product.value = Resource.Success(it)
            }.onError {
                _product.value = Resource.Error(it.messageRes)
            }
            addToHistoryUseCase(id)
        }
    }
}
