package com.ybcoding.tajir.main.ui.screens.liked

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.ui.composables.EmptyContainer
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveIconButton
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.ui.composables.ProductListItem
import com.ybcoding.tajir.settings.ui.components.listItemShape

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LikedScreen(
    products: Resource<List<Product>>,
    modifier: Modifier = Modifier,
    onClick: (Product) -> Unit
) {
    ResourceContainer(products, modifier) { products ->
        EmptyContainer(
            products.isEmpty(), Icons.Default.Favorite,
            stringResource(R.string.your_favorite_products_will_show_up_here),
            Modifier.fillMaxSize()
        ) {
            Scaffold(Modifier.fillMaxSize()) {
                LazyColumn(
                    contentPadding = it + PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    itemsIndexed(products, { index, it -> it.id }) { i, product ->
                        ProductListItem(
                            product,
                            modifier = Modifier.fillMaxWidth(),
                            shape = listItemShape(i, products.size),
                            background = MaterialTheme.colorScheme.surfaceContainerLow,
                            trailingContent = {
                                Row(
                                    Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    ExpressiveIconButton(
                                        Icons.Default.FavoriteBorder,
                                        size = IconButtonDefaults.mediumIconSize,
                                    ) {

                                    }
                                    ExpressiveButton(
                                        stringResource(R.string.add_to_cart),
                                        ButtonDefaults.MediumContainerHeight,
                                        icon = Icons.Default.AddShoppingCart,
                                    ) {

                                    }
                                }
                            }
                        ) {
                            onClick(product)
                        }
                    }
                }
            }
        }
    }
}