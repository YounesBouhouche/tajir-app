package com.ybcoding.tajir.main.ui.screens.cart

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.Cart
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.ui.composables.CartProductListItem
import com.ybcoding.tajir.core.ui.composables.EmptyContainer
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.theme.ExtendedTypography
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.core.ui.util.containerClip
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.main.ui.CartAction
import com.ybcoding.tajir.settings.ui.components.listItemShape

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class,
    ExperimentalMaterial3ExpressiveApi::class
)
@Composable
fun CartScreen(
    cart: Resource<Cart>,
    loadingVariant: Int?,
    modifier: Modifier = Modifier,
    onNavigateToItem: (Product) -> Unit = {},
    onAction: (CartAction) -> Unit = {},
) {
    var expanded by remember { mutableStateOf<Int?>(null) }
    EmptyContainer(
        (cart as? Resource.Success)?.data?.products?.isEmpty() ?: true,
        Icons.Default.ShoppingCart,
        stringResource(R.string.your_cart_items_will_show_up_here),
        modifier
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = .7f),
                contentColor = MaterialTheme.colorScheme.primary,
                shape = MaterialTheme.shapes.extraLarge,
                modifier = Modifier.fillMaxWidth().padding(16.dp).statusBarsPadding()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        "Cart",
                        style = MaterialTheme.typography.bodySmall,
                    )
                    Text(
                        ((cart as? Resource.Success)?.data?.totalPrice ?: 0f).formatAsDZD(),
                        style = ExtendedTypography.numberLarge,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            ResourceContainer(cart, Modifier.containerClip().fillMaxSize()) { cart ->
                LazyColumn(
                    modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp)
                            + PaddingValues(bottom = ButtonDefaults.LargeContainerHeight + 16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    itemsIndexed(cart.products, { index, it -> it.id }) { index, item ->
                        CartProductListItem(
                            item,
                            expanded == index,
                            {
                                expanded = if (it) index else null
                            },
                            shape = listItemShape(index, cart.products.size, true),
                            loadingVariant = loadingVariant,
                            onQuantityChange = { id, quantity ->
                                onAction(CartAction.EditVariant(id, quantity))
                            },
                            onRemove = {
                                onAction(CartAction.RemoveVariants(it))
                            }
                        ) {
                            onNavigateToItem(item.product)
                        }
                    }
                }
            }
        }
    }
}
