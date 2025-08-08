package com.ybcoding.tajir.main.ui.screens.cart

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.core.domain.models.Cart
import com.ybcoding.tajir.core.domain.models.Order
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.ui.CartAction
import com.ybcoding.tajir.main.ui.CartUiState

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CartRouteScreen(
    cart: Resource<Cart>,
    order: Resource<Order>,
    addresses: List<ShippingAddress>,
    uiState: CartUiState,
    onNavigateToItem: (Product) -> Unit,
    modifier: Modifier = Modifier,
    onAction: (CartAction) -> Unit,
) {
    val size = ButtonDefaults.LargeContainerHeight
    val transitionSpec:  AnimatedContentTransitionScope<CartRoutePage>.() -> ContentTransform = {
        val initial = initialState.index
        val target = targetState.index
        when {
            initial < target -> slideInHorizontally { it } togetherWith  slideOutHorizontally { -it }
            else -> slideInHorizontally { -it } togetherWith  slideOutHorizontally { it }
        }
    }
    Box(modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = uiState.currentPage,
            modifier = Modifier.fillMaxSize(),
            transitionSpec = transitionSpec,
            label = "",
        ) { page ->
            when(page) {
                CartRoutePage.Cart -> {
                    CartScreen(
                        cart,
                        uiState.loadingVariant,
                        onNavigateToItem = onNavigateToItem,
                        onAction = onAction
                    )
                }
                CartRoutePage.Checkout -> {
                    CheckoutScreen(
                        order,
                        addresses,
                        uiState.addressSheetVisible,
                        uiState.addressLoading,
                        onAction
                    )
                }
                CartRoutePage.Placed -> {
                    PlacedOrderScreen()
                }
            }
        }
        AnimatedVisibility(
            (uiState.currentPage != CartRoutePage.Cart) or ((cart as? Resource.Success)?.data?.products?.isNotEmpty() == true),
            Modifier
                .align(Alignment.BottomCenter)
                .offset(y = (-16).dp),
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
        ) {
            ExpressiveButton(
                text = uiState.currentPage.buttonText,
                icon = uiState.currentPage.buttonIcon,
                size = size,
                onClick = {
                    if (!uiState.loading) when(uiState.currentPage) {
                        CartRoutePage.Cart -> onAction(CartAction.Checkout)
                        CartRoutePage.Checkout -> onAction(CartAction.Place)
                        CartRoutePage.Placed -> onAction(CartAction.Finish)
                    }
                },
                loading = uiState.loading,
                enabled =
                    (uiState.currentPage != CartRoutePage.Checkout) or
                            ((order as? Resource.Success)?.data?.shippingAddress != null)
            )
        }
    }
}