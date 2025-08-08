package com.ybcoding.tajir.main.ui.routes

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Star
import androidx.compose.ui.graphics.vector.ImageVector
import com.ybcoding.tajir.R

enum class Routes(
    val title: Int,
    val unselectedIcon: ImageVector,
    val selectedIcon: ImageVector,
    val destination: NavRoutes,
) {
    Home(
        R.string.home,
        Icons.Outlined.Home,
        Icons.Default.Home,
        NavRoutes.Home,
    ),
    Liked(
        R.string.liked,
        Icons.Outlined.FavoriteBorder,
        Icons.Default.Favorite,
        NavRoutes.Liked,
    ),
    Cart(
        R.string.cart,
        Icons.Outlined.ShoppingCart,
        Icons.Default.ShoppingCart,
        NavRoutes.Cart,
    ),
    Profile(
        R.string.profile,
        Icons.Outlined.Person,
        Icons.Default.Person,
        NavRoutes.Profile,
    ),
}
