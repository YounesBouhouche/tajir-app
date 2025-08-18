package com.ybcoding.tajir.main.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.main.ui.routes.NavRoutes
import com.ybcoding.tajir.main.ui.screens.cart.CartRouteScreen
import com.ybcoding.tajir.main.ui.screens.home.HomeScreen
import com.ybcoding.tajir.main.ui.screens.home.SearchResultScreen
import com.ybcoding.tajir.main.ui.screens.liked.LikedScreen
import com.ybcoding.tajir.main.ui.screens.orders.OrderScreen
import com.ybcoding.tajir.main.ui.screens.product.ProductScreen
import com.ybcoding.tajir.main.ui.screens.profile.HistoryScreen
import com.ybcoding.tajir.main.ui.screens.profile.OrdersScreen
import com.ybcoding.tajir.main.ui.screens.profile.ProfileScreen
import com.ybcoding.tajir.main.ui.screens.profile.RatingsScreen
import com.ybcoding.tajir.main.ui.screens.profile.ShippingAddressesScreen
import soup.compose.material.motion.animation.materialFadeThroughIn
import soup.compose.material.motion.animation.materialFadeThroughOut


@Composable
fun NavigationScreen(
    navController: NavHostController,
    viewModel: MainViewModel,
    cartViewModel: CartViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val cartUiState by cartViewModel.uiState.collectAsState()
    val searchState by viewModel.searchState.collectAsState()
    val user by viewModel.user.collectAsState()
    val cart by cartViewModel.cart.collectAsState()
    val order by cartViewModel.order.collectAsState()
    val favorites by viewModel.favorites.collectAsState()
    val shippingAddresses = user.shippingAddresses
    NavHost(
        navController = navController,
        startDestination = NavRoutes.Home,
        enterTransition = { materialFadeThroughIn() },
        exitTransition = { materialFadeThroughOut() },
        modifier = modifier.fillMaxSize()
    ) {
        composable<NavRoutes.Home> {
            HomeScreen(
                uiState,
                searchState,
                viewModel::onAction,
                {
                    viewModel.onSearchAction(it)
                    if (it is SearchAction.Search)
                        navController.navigate(NavRoutes.Search)
                },
            ) {
                navController.navigate(NavRoutes.Product(it.id))
            }
        }
        composable<NavRoutes.Search> {
            SearchResultScreen(searchState) {
                navController.navigate(NavRoutes.Product(it)) {
                    launchSingleTop = true
                }
            }
        }
        composable<NavRoutes.Liked> {
            LaunchedEffect(Unit) {
                viewModel.onAction(Action.RefreshFavorites)
            }
            LikedScreen(favorites) {
                navController.navigate(NavRoutes.Product(it.id))
            }
        }
        composable<NavRoutes.Cart> {
            CartRouteScreen(
                cart,
                order,
                shippingAddresses,
                cartUiState,
                {
                    navController.navigate(NavRoutes.Product(it.id))
                },
                onAction = cartViewModel::onAction
            )
        }
        composable<NavRoutes.Profile> {
            ProfileScreen(
                user,
                uiState.userImageLoading,
                viewModel::onAction,
                onNavigate = navController::navigate
            ) {
                navController.navigateUp()
            }
        }
        composable<NavRoutes.Ratings> {
            RatingsScreen(Modifier.fillMaxSize()) {
                navController.navigate(NavRoutes.Product(it))
            }
        }
        composable<NavRoutes.ShippingAddresses> {
            ShippingAddressesScreen(shippingAddresses, 0)
        }
        composable<NavRoutes.Product> { entry ->
            val id = entry.toRoute<NavRoutes.Product>().id
            ProductScreen(id, navController::navigateUp) {
                cartViewModel.onAction(CartAction.AddToCart(id, it))
            }
        }
        composable<NavRoutes.History> {
            HistoryScreen(Modifier.fillMaxSize()) {
                navController.navigate(NavRoutes.Product(it))
            }
        }
        composable<NavRoutes.Orders> {
            OrdersScreen(Modifier.fillMaxSize()) {
                navController.navigate(NavRoutes.Order(it))
            }
        }
        composable<NavRoutes.Order> { entry ->
            val id = entry.toRoute<NavRoutes.Order>().id
            OrderScreen(id, navController::navigateUp) {
                navController.navigate(NavRoutes.Product(it)) {
                    launchSingleTop = true
                }
            }
        }
    }
}