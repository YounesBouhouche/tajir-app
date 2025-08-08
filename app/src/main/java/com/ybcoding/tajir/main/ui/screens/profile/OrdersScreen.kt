package com.ybcoding.tajir.main.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AllInbox
import androidx.compose.material.icons.filled.ArrowCircleDown
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.Order
import com.ybcoding.tajir.core.domain.models.OrderStatus
import com.ybcoding.tajir.core.ui.composables.EmptyContainer
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.util.containerClip
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.settings.ui.components.listItemShape
import org.koin.compose.viewmodel.koinViewModel
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OrdersScreen(modifier: Modifier = Modifier, onOpenOrder: (Int) -> Unit) {
    val viewModel = koinViewModel<OrdersViewModel>()
    val orders by viewModel.state.collectAsState()
    ResourceContainer(orders, modifier) { orders ->
        EmptyContainer(
            orders.isEmpty(),
            Icons.Default.AllInbox,
            stringResource(R.string.your_orders_will_show_up_here),
        ) {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(stringResource(R.string.my_orders))
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        )
                    )
                },
                contentWindowInsets = ScaffoldDefaults.contentWindowInsets.exclude(WindowInsets.navigationBars),
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Column(Modifier
                    .fillMaxSize()
                    .padding(it)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .containerClip(MaterialTheme.colorScheme.surface)
                            .fillMaxSize(),
                        contentPadding = PaddingValues(16.dp) +
                                WindowInsets.navigationBars.asPaddingValues(),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        itemsIndexed(orders, { index, it -> it.id }) { index, it ->
                            OrderListItem(
                                it,
                                shape = listItemShape(index, orders.size)
                            ) {
                                onOpenOrder(it.id)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterialApi::class)
@Composable
fun OrderListItem(
    order: Order,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.extraLarge,
    onOpenOrder: () -> Unit
) {
    Column(modifier.clip(shape)
        .background(MaterialTheme.colorScheme.surfaceContainer)
        .clickable(onClick = onOpenOrder)
        .padding(24.dp)
        .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    order.getTitle(),
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    "Total: ${order.total.formatAsDZD()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                AssistChip({}, {
                    Text(stringResource(order.status.stringResId))
                })
            }
            Box(
                Modifier.size(60.dp)
                    .clip(MaterialShapes.Cookie9Sided.toShape())
                    .background(MaterialTheme.colorScheme.surfaceContainerLow),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    order.status.icon,
                    null,
                    Modifier.fillMaxSize(.4f)
                )
            }
        }
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when(order.status) {
                OrderStatus.REQUESTED -> {
                    ExpressiveButton(
                        stringResource(R.string.delete),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.Delete,
                        outlined = true
                    ) {

                    }
                    ExpressiveButton(
                        stringResource(R.string.place),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.ArrowCircleDown,
                        onClick = onOpenOrder,
                    )
                }
                OrderStatus.PENDING -> {
                    ExpressiveButton(
                        stringResource(R.string.cancel),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.Cancel,
                        outlined = true,
                    ) {

                    }
                    ExpressiveButton(
                        stringResource(R.string.details),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.ChevronRight,
                        onClick = onOpenOrder,
                    )
                }
                OrderStatus.ACCEPTED -> {
                    ExpressiveButton(
                        stringResource(R.string.history),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.History,
                        outlined = true,
                        onClick = onOpenOrder
                    )
                    ExpressiveButton(
                        stringResource(R.string.save_receipt),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.Download
                    ) {

                    }
                }
                OrderStatus.REJECTED -> {
                    ExpressiveButton(
                        stringResource(R.string.report),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.Report,
                        outlined = true
                    ) {

                    }
                    ExpressiveButton(
                        stringResource(R.string.retry),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.RestartAlt
                    ) {

                    }
                }
                OrderStatus.DELIVERED -> {
                    ExpressiveButton(
                        stringResource(R.string.history),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.History,
                        outlined = true,
                        onClick = onOpenOrder,
                    )
                    ExpressiveButton(
                        stringResource(R.string.save_receipt),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.Download
                    ) {

                    }
                }
                OrderStatus.CANCELLED -> {
                    ExpressiveButton(
                        stringResource(R.string.history),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.History,
                        outlined = true
                    ) {

                    }
                    ExpressiveButton(
                        stringResource(R.string.retry),
                        ButtonDefaults.MediumContainerHeight,
                        Modifier.weight(1f),
                        Icons.Default.RestartAlt
                    ) {

                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun OrderListItemPreview() {
    LazyColumn {
        items(5) {
            OrderListItem(
                Order(
                    id = it,
                    barcode = "$it",
                    subtotal = 3495f,
                    shipping = 20f,
                    discount = 10f,
                    total = 3505f,
                    placed = it % 2 == 0,
                    shippingAddress = null,
                    products = emptyList(),
                    date = LocalDateTime.now()
                ),
                shape = listItemShape(it, 5)
            ) {

            }
        }
    }
}