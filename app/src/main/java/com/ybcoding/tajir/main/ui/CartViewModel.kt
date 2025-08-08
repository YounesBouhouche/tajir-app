package com.ybcoding.tajir.main.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.domain.models.Cart
import com.ybcoding.tajir.core.domain.models.Order
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.core.ui.util.Resource.Error
import com.ybcoding.tajir.core.ui.util.Resource.Idle
import com.ybcoding.tajir.core.ui.util.Resource.Loading
import com.ybcoding.tajir.core.ui.util.Resource.Success
import com.ybcoding.tajir.core.util.AccountManager
import com.ybcoding.tajir.main.domain.models.AddToCartRequest
import com.ybcoding.tajir.main.domain.models.AddToCartRequestItem
import com.ybcoding.tajir.main.domain.models.EditCartVariantRequest
import com.ybcoding.tajir.main.domain.models.RemoveVariantsFromCartRequest
import com.ybcoding.tajir.main.domain.models.SetOrderAddressRequest
import com.ybcoding.tajir.main.domain.use_cases.AddToCartUseCase
import com.ybcoding.tajir.main.domain.use_cases.CheckoutUseCase
import com.ybcoding.tajir.main.domain.use_cases.EditVariantUseCase
import com.ybcoding.tajir.main.domain.use_cases.PlaceUseCase
import com.ybcoding.tajir.main.domain.use_cases.RemoveVariantUseCase
import com.ybcoding.tajir.main.domain.use_cases.SetAddressUseCase
import com.ybcoding.tajir.main.ui.CartAction.*
import com.ybcoding.tajir.main.ui.screens.cart.CartRoutePage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CartViewModel(
    accountManager: AccountManager,
    val addToCartUseCase: AddToCartUseCase,
    val editVariant: EditVariantUseCase,
    val removeVariant: RemoveVariantUseCase,
    val setAddress: SetAddressUseCase,
    val checkoutUseCase: CheckoutUseCase,
    val placeUseCase: PlaceUseCase,
): ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState = _uiState.asStateFlow()

    val user = accountManager.user
    private val _product = MutableStateFlow<Resource<Product>>(Idle)
    val product = _product.asStateFlow()
    private val _cart = MutableStateFlow<Resource<Cart>>(Idle)
    val cart = _cart.asStateFlow()
    private val _order = MutableStateFlow<Resource<Order>>(Idle)
    val order = _order.asStateFlow()

    fun onAction(action: CartAction) {
        when(action) {
            is AddToCart -> {
                _cart.value = Loading
                viewModelScope.launch(Dispatchers.IO) {
                    val items = action.variants.map { variant ->
                        AddToCartRequestItem(
                            action.id,
                            variant.id,
                            variant.quantity
                        )
                    }
                    addToCartUseCase(AddToCartRequest(items))
                        .onSuccess {
                            _cart.value = Success(it)
                        }
                        .onError {
                            _cart.value = Error(it.messageRes)
                        }
                }
            }

            Checkout -> {
                _uiState.update {
                    it.copy(loading = true)
                }
                viewModelScope.launch(Dispatchers.IO) {
                    checkoutUseCase().onSuccess {
                        _order.value = Success(it)
                        _cart.value = Success(Cart())
                        _uiState.update { state ->
                            state.copy(currentPage = CartRoutePage.Checkout, loading = false)
                        }
                    }.onError {
                        _uiState.update { state ->
                            state.copy(loading = false)
                        }
                    }
                }
            }

            Place -> {
                (_order.value as? Success)?.data?.id?.let { orderId ->
                    _uiState.update {
                        it.copy(loading = true)
                    }
                    viewModelScope.launch(Dispatchers.IO) {
                        placeUseCase(orderId)
                            .onSuccess {
                                _uiState.update {
                                    it.copy(loading = false, currentPage = CartRoutePage.Placed)
                                }
                            }.onError {
                                _uiState.update { state ->
                                    state.copy(loading = false)
                                }
                                _order.value = Error(it.messageRes)
                            }
                    }
                }
            }
            Finish -> {
                _uiState.update {
                    it.copy(currentPage = CartRoutePage.Cart)
                }
            }
            is EditVariant -> {
                _uiState.update {
                    it.copy(loadingVariant = action.id)
                }
                viewModelScope.launch(Dispatchers.IO) {
                    editVariant(EditCartVariantRequest(action.id, action.quantity))
                        .onSuccess {
                            _cart.value = Success(it)
                        }
                    _uiState.update {
                        it.copy(loadingVariant = null)
                    }
                }
            }
            is RemoveVariants -> {
                _uiState.update {
                    it.copy(loading = true)
                }
                viewModelScope.launch(Dispatchers.IO) {
                    removeVariant(RemoveVariantsFromCartRequest(action.items))
                        .onSuccess {
                            _cart.value = Success(it)
                        }
                    _uiState.update {
                        it.copy(loading = false)
                    }
                }
            }

            is SetAddress -> {
                _uiState.update {
                    it.copy(addressLoading = true)
                }
                viewModelScope.launch(Dispatchers.IO) {
                    (_order.value as? Success)?.data?.id?.let { orderId ->
                        setAddress(SetOrderAddressRequest(orderId, action.address.id))
                            .onSuccess {
                                _order.value = Success(it)
                            }
                    }
                    _uiState.update {
                        it.copy(addressLoading = false, addressSheetVisible = false)
                    }
                }
            }

            HideAddressSheet -> {
                _uiState.update {
                    it.copy(addressSheetVisible = false)
                }
            }
            ShowAddressSheet -> {
                _uiState.update {
                    it.copy(addressSheetVisible = true)
                }
            }
        }
    }

    init {
        viewModelScope.launch {
            user.collectLatest { user ->
                user.cart?.let { cart ->
                    _cart.value = Success(cart)
                }
            }
        }
    }
}
