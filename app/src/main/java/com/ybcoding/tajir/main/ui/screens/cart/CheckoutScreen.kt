package com.ybcoding.tajir.main.ui.screens.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.domain.models.Order
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.theme.AppTheme
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.core.ui.util.containerClip
import com.ybcoding.tajir.main.ui.CartAction
import com.ybcoding.tajir.settings.ui.components.SettingsItem
import com.ybcoding.tajir.settings.ui.components.SettingsList
import com.ybcoding.tajir.settings.ui.components.listItemShape

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CheckoutScreen(
    order: Resource<Order>,
    addresses: List<ShippingAddress>,
    sheetVisible: Boolean,
    loading: Boolean,
    onAction: (CartAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    ResourceContainer(
        order,
        modifier.fillMaxSize()
    ) { order ->
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = MaterialTheme.shapes.extraLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .statusBarsPadding()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Text(
                        "Order: ${order.barcode}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Subtotal",
                            style = MaterialTheme.typography.bodyLarge,
                        )
                        Text(
                            "$${order.subtotal}",
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Shipping",
                            style = MaterialTheme.typography.bodyLarge,
                        )
                        Text(
                            "$${order.shipping ?: 0}",
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Discount",
                            style = MaterialTheme.typography.bodyLarge,
                        )
                        Text(
                            "-$${order.discount ?: 0}",
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Total",
                            style = MaterialTheme.typography.headlineLarge,
                        )
                        Text(
                            "$${order.total}",
                            style = MaterialTheme.typography.headlineLarge,
                        )
                    }
                }
            }
            LazyColumn(
                Modifier.containerClip().fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
                        + PaddingValues(bottom = ButtonDefaults.LargeContainerHeight + 16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                item {
                    SettingsList(R.string.addresses) {
                        DetailsItem(
                            title = "Shipping Address",
                            text = order.shippingAddress?.let { "$it" } ?: "Not specified",
                            icon = Icons.Default.LocationOn,
                            index = 0,
                            itemsCount = 2,
                        ) {
                            onAction(CartAction.ShowAddressSheet)
                        }
                        DetailsItem(
                            title = "Billing Address",
                            text = "Not specified",
                            icon = Icons.Default.CreditCard,
                            index = 1,
                            itemsCount = 2,
                        ) {

                        }
                    }
                }
            }
        }
    }
    ShippingAddressSheet(
        visible = sheetVisible,
        onDismissRequest = {
            onAction(CartAction.ShowAddressSheet)
        },
        addresses = addresses,
        loading = loading,
        onConfirm = {
            onAction(CartAction.SetAddress(it))
        }
    )
}

@Composable
private fun DetailsItem(
    title: String,
    text: String,
    icon: ImageVector,
    index: Int,
    itemsCount: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    SettingsItem(
        upperText = title,
        headline = text,
        modifier = modifier.fillMaxWidth(),
        background = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = listItemShape(index, itemsCount),
        onClick = onClick,
        leadingContent = {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.padding(4.dp).size(36.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    )
}
