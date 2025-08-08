package com.ybcoding.tajir.main.ui.screens.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.ArrowCircleDown
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.LinearScale
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TwoRowsTopAppBar
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.OrderStatus
import com.ybcoding.tajir.core.ui.composables.ExpressiveIconButton
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.main.ui.composables.ProductListItem
import com.ybcoding.tajir.main.ui.screens.product.OrderViewModel
import com.ybcoding.tajir.main.ui.screens.profile.ProfileButton
import com.ybcoding.tajir.settings.ui.components.listItemShape
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OrderScreen(
    id: Int,
    back: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenProduct: (Int) -> Unit,
) {
    val viewModel = koinViewModel<OrderViewModel>()
    val order by viewModel.order.collectAsState()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    LaunchedEffect(id) {
        viewModel.getOrder(id)
    }
    ResourceContainer(order, modifier) { order ->
        Scaffold(
            topBar = {
                TwoRowsTopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.order_details),
                            style =
                                if (it) MaterialTheme.typography.headlineLarge
                                else LocalTextStyle.current,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(bottom = if (it) 8.dp else 0.dp)
                        )
                    },
                    subtitle = {
                        if (it)
                            Text(
                                text = "Status: ${stringResource(order.status.stringResId)}",
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                    },
                    titleHorizontalAlignment = Alignment.CenterHorizontally,
                    navigationIcon = {
                        ExpressiveIconButton(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            onClick = back,
                            size = IconButtonDefaults.smallIconSize
                        )
                    },
                    scrollBehavior = scrollBehavior
                )
            },
            modifier = Modifier.fillMaxSize().nestedScroll(scrollBehavior.nestedScrollConnection),
        ) {
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = it + PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                item {
                    Row(
                        Modifier
                            .padding(top = 24.dp, bottom = 32.dp)
                            .padding(horizontal = 24.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
                    ) {
                        when(order.status) {
                            OrderStatus.REQUESTED -> {
                                ProfileButton(
                                    text = stringResource(R.string.edit),
                                    icon = Icons.Default.Edit,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.place),
                                    icon = Icons.Default.ArrowCircleDown,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.delete),
                                    icon = Icons.Default.Delete,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                            }
                            OrderStatus.PENDING -> {
                                ProfileButton(
                                    text = stringResource(R.string.contact_seller),
                                    icon = Icons.AutoMirrored.Filled.Chat,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
//                                ProfileButton(
//                                    text = stringResource(R.string.view_details),
//                                    icon = Icons.Default.Visibility,
//                                    modifier = Modifier.weight(1f),
//                                    onClick = { }
//                                )
                                ProfileButton(
                                    text = stringResource(R.string.cancel),
                                    icon = Icons.Default.Cancel,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                            }
                            OrderStatus.ACCEPTED -> {
                                ProfileButton(
                                    text = stringResource(R.string.save_date),
                                    icon = Icons.Default.Event,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.follow_package),
                                    icon = Icons.Default.LinearScale,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.contact_seller),
                                    icon = Icons.AutoMirrored.Filled.Chat,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                            }
                            OrderStatus.REJECTED -> {
                                ProfileButton(
                                    text = stringResource(R.string.retry),
                                    icon = Icons.Default.RestartAlt,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.report),
                                    icon = Icons.Default.Report,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                            }
                            OrderStatus.DELIVERED -> {
                                ProfileButton(
                                    text = stringResource(R.string.rate_order),
                                    icon = Icons.Default.Star,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.save_receipt),
                                    icon = Icons.Default.Download,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.pickup),
                                    icon = Icons.Default.LocationOn,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                            }
                            OrderStatus.CANCELLED -> {
                                ProfileButton(
                                    text = stringResource(R.string.retry),
                                    icon = Icons.Default.RestartAlt,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                                ProfileButton(
                                    text = stringResource(R.string.delete),
                                    icon = Icons.Default.Delete,
                                    modifier = Modifier.weight(1f),
                                    onClick = { }
                                )
                            }
                        }
                    }
                }
                itemsIndexed(order.products, key = { _, item -> item.id }) { index, product ->
                    ProductListItem(
                        product = product.product,
                        onClick = { onOpenProduct(product.id) },
                        shape = listItemShape(index, order.products.size),
                    )
                }
            }
        }
    }
}