package com.ybcoding.tajir.main.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.ui.composables.EmptyContainer
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveIconButton
import com.ybcoding.tajir.main.ui.composables.HeaderContainer
import com.ybcoding.tajir.settings.ui.components.SettingsItem
import com.ybcoding.tajir.settings.ui.components.listItemShape
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ShippingAddressesScreen(
    shippingAddresses: List<ShippingAddress>,
    default: Int,
) {
    val viewModel = koinViewModel<ShippingAddressViewModel>()
    val state by viewModel.uiState.collectAsState()
    EmptyContainer(
        shippingAddresses.isEmpty(),
        Icons.Default.LocalShipping,
        stringResource(R.string.your_locations_will_show_up_here),
        trailingContent = {
            ExpressiveButton(
                stringResource(R.string.add_address),
                ButtonDefaults.MediumContainerHeight
            ) {

            }
        }
    ) {

    }
    val defaultAddress = shippingAddresses.firstOrNull { it.id == default } ?: shippingAddresses.first()
    Box(Modifier.fillMaxSize()) {
        HeaderContainer(
            {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        "Default address",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        defaultAddress.streetAddress,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        "${defaultAddress.state}, ${defaultAddress.city} ${defaultAddress.zipCode}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        defaultAddress.country,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        ) {
            LazyColumn(
                Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                itemsIndexed(shippingAddresses, { index, it -> it.id }) { index, it ->
                    SettingsItem(
                        upperText = it.country,
                        headline = it.streetAddress,
                        supporting = "${it.state} - ${it.city}",
                        shape = listItemShape(index, shippingAddresses.size),
                        background = MaterialTheme.colorScheme.surfaceContainerHigh,
                        trailingContent = {
                            ExpressiveIconButton(
                                Icons.Default.ChevronRight,
                                size = IconButtonDefaults.mediumIconSize,
                                colors = IconButtonDefaults.filledTonalIconButtonColors()
                            ) {

                            }
                        }
                    )
                }
            }
        }
        ExpressiveButton(
            text = "Add address",
            icon = Icons.Default.Add,
            size = ButtonDefaults.LargeContainerHeight,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = (-16).dp)
                .navigationBarsPadding(),
        ) {
            viewModel.onAction(ShippingAddressAction.ShowSheet)
        }
    }
    AddShippingAddressBottomSheet(state, viewModel::onAction)
}