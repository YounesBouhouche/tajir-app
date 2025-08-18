package com.ybcoding.tajir.main.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import com.ybcoding.tajir.core.ui.util.Event
import com.ybcoding.tajir.core.ui.util.EventBus.sendEvent
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.core.ui.util.Resource.Error
import com.ybcoding.tajir.core.ui.util.Resource.Idle
import com.ybcoding.tajir.core.ui.util.Resource.Loading
import com.ybcoding.tajir.core.ui.util.Resource.Success
import com.ybcoding.tajir.core.util.AccountManager
import com.ybcoding.tajir.main.domain.ProductQueryType
import com.ybcoding.tajir.main.domain.models.SearchRequest
import com.ybcoding.tajir.main.domain.use_cases.GetCategoriesUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetFavoritesUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetProductsUseCase
import com.ybcoding.tajir.main.domain.use_cases.LogoutUseCase
import com.ybcoding.tajir.main.domain.use_cases.SearchUseCase
import com.ybcoding.tajir.main.domain.use_cases.SetUserImageUseCase
import com.ybcoding.tajir.main.ui.Action.Logout
import com.ybcoding.tajir.main.ui.Action.Refresh
import com.ybcoding.tajir.main.ui.Action.SelectCategory
import com.ybcoding.tajir.main.ui.Action.SelectVariants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    val accountManager: AccountManager,
    val logout: LogoutUseCase,
    val getProducts: GetProductsUseCase,
    val getCategories: GetCategoriesUseCase,
    val getFavorites: GetFavoritesUseCase,
    val search: SearchUseCase,
    val setUserImage: SetUserImageUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()
    private val _favorites = MutableStateFlow<Resource<List<Product>>>(Idle)
    val favorites = _favorites.asStateFlow()
    private val _searchResults = MutableStateFlow(SearchState())
    val searchState = _searchResults.asStateFlow()

    val user = accountManager.user

    fun onAction(action: Action) {
        when(action) {
            is Refresh -> {
                val popularLoading = ProductQueryType.POPULAR in action.types
                val newestLoading = ProductQueryType.NEWEST in action.types
                val recommendedLoading = ProductQueryType.RECOMMENDED in action.types
                _uiState.update { state ->
                    state.copy(
                        isLoading = true,
                        popular = if (popularLoading) Loading else state.popular,
                        newest = if (newestLoading) Loading else state.newest,
                        recommended = if (recommendedLoading) Loading else state.recommended,
                    )
                }
                viewModelScope.launch(Dispatchers.IO) {
                    action.types.forEach { type ->
                        getProducts(_uiState.value.category, type)
                            .onSuccess { products ->
                                _uiState.update {
                                    when(type) {
                                        ProductQueryType.POPULAR ->
                                            it.copy(popular = Success(products))
                                        ProductQueryType.NEWEST ->
                                            it.copy(newest = Success(products))
                                        ProductQueryType.RECOMMENDED ->
                                            it.copy(recommended = Success(products))
                                    }
                                }
                            }
                    }
                    _uiState.update {
                        it.copy(isLoading = false)
                    }
                }
            }

            Logout -> {
                viewModelScope.launch {
                    accountManager.logout()
                    sendEvent(Event.LaunchAuthActivity)
                }
            }

            is SelectCategory -> {
                _uiState.update {
                    it.copy(category = action.category)
                }
                onAction(Refresh())
            }

            is SelectVariants -> _uiState.update {
                it.copy(selectedVariants = action.variants)
            }

            is Action.SetUserImage -> {
                _uiState.update {
                    it.copy(userImageLoading = true)
                }
                viewModelScope.launch(Dispatchers.IO) {
                    setUserImage(action.image)
                        .onSuccess {
                            accountManager.update(it)
                        }
                        .onError {
//                            sendEvent(Event.ShowError(it))
                        }
                    _uiState.update {
                        it.copy(userImageLoading = false)
                    }
                }
            }

            Action.RefreshFavorites -> {
                _favorites.value = Loading
                viewModelScope.launch(Dispatchers.IO) {
                    getFavorites()
                        .onSuccess {
                            _favorites.value = Success(it)
                        }.onError {
                            _favorites.value = Error(it)
                        }
                }
            }

            Action.RefreshCategories -> {
                viewModelScope.launch(Dispatchers.IO) {
                    getCategories().onSuccess {
                        _uiState.update { state ->
                            state.copy(categories = it)
                        }
                    }
                }
            }
        }
    }
    fun onSearchAction(action: SearchAction) {
        when(action) {
            is SearchAction.SetCategories -> {
                _searchResults.update {
                    it.copy(categories = action.categories)
                }
            }
            is SearchAction.SetRange -> {
                _searchResults.update {
                    it.copy(range = action.range)
                }
            }
            is SearchAction.Search -> {
                viewModelScope.launch(Dispatchers.IO) {
                    search(
                        SearchRequest(
                            action.query,
                            _searchResults.value.categories.map { it.id },
                            _searchResults.value.range?.start,
                            _searchResults.value.range?.endInclusive,
                        )
                    ).onSuccess {
                        _searchResults.update { state ->
                            state.copy(result = Success(it))
                        }
                    }.onError {
                        _searchResults.update { state ->
                            state.copy(result = Error(it))
                        }
                    }
                }
            }
        }
    }

    init {
        onAction(Refresh(ProductQueryType.entries))
        onAction(Action.RefreshFavorites)
        onAction(Action.RefreshCategories)
    }
}
