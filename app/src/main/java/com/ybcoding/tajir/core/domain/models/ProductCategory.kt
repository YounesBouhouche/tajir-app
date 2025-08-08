package com.ybcoding.tajir.core.domain.models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.DevicesOther
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Sports
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Toys
import androidx.compose.ui.graphics.vector.ImageVector
import com.ybcoding.tajir.R

enum class ProductCategory(val label: Int, val icon: ImageVector) {
    ALL(R.string.all, Icons.Default.Category),
    ELECTRONICS(R.string.electronics, Icons.Default.DevicesOther),
    FASHION(R.string.fashion, Icons.Default.Checkroom),
    HOME(R.string.home, Icons.Default.Home),
    BEAUTY(R.string.beauty, Icons.Default.Diamond),
    SPORTS(R.string.sports, Icons.Default.SportsGymnastics),
    TOYS(R.string.toys, Icons.Default.Toys);
}