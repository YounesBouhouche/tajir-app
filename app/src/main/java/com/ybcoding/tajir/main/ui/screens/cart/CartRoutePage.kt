package com.ybcoding.tajir.main.ui.screens.cart

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowCircleDown
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ShoppingCartCheckout
import androidx.compose.ui.graphics.vector.ImageVector

enum class CartRoutePage(
    val index: Int,
    val title: String,
    val buttonText: String,
    val buttonIcon: ImageVector
) {
    Cart(0, "Cart", "Checkout", Icons.Default.ShoppingCartCheckout),
    Checkout(1, "Checkout", "Place", Icons.Default.ArrowCircleDown),
    Placed(2, "Order", "Back to Cart", Icons.AutoMirrored.Filled.ArrowBack)
}