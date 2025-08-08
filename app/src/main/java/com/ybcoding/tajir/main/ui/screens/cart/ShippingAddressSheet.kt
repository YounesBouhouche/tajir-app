package com.ybcoding.tajir.main.ui.screens.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.domain.models.Variant
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveOutlinedButton
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.main.ui.models.UiVariant
import com.ybcoding.tajir.settings.ui.components.SettingsItem
import com.ybcoding.tajir.settings.ui.components.SettingsList
import com.ybcoding.tajir.settings.ui.components.listItemShape
import com.ybcoding.tajir.settings.ui.util.SettingData


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ShippingAddressSheet(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    addresses: List<ShippingAddress>,
    loading: Boolean,
    onConfirm: (ShippingAddress) -> Unit
) {
    val size = ButtonDefaults.MediumContainerHeight
    var selected by remember { mutableIntStateOf(0) }
    if (visible)
        ModalBottomSheet(
            onDismissRequest = onDismissRequest,
            sheetState = rememberModalBottomSheetState(
                skipPartiallyExpanded = true,
                confirmValueChange = {
                    (it != SheetValue.Hidden) or !loading
                })
        ) {
            LazyColumn(
                contentPadding =
                    PaddingValues(16.dp, 8.dp, 16.dp, 0.dp)
                            + WindowInsets.navigationBars.asPaddingValues(),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Text(
                        stringResource(R.string.select_address),
                        Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleLargeEmphasized
                    )
                }
                item {
                    SettingsList(null) {
                        addresses.forEachIndexed { index, address ->
                            SettingsItem(
                                headline = address.streetAddress,
                                supporting = "${address.city} - ${address.state} - ${address.country}",
                                useCheckbox = true,
                                leadingContent = {
                                    RadioButton(
                                        index == selected,
                                        {
                                            if (!loading) selected = index
                                        }
                                    )
                                },
                                onClick = {
                                    if (!loading) selected = index
                                },
                                shape = listItemShape(index, addresses.size),
                            )
                        }
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        ExpressiveOutlinedButton(
                            text = stringResource(R.string.cancel),
                            size = size,
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.Cancel,
                            enabled = !loading,
                            onClick = onDismissRequest
                        )
                        ExpressiveButton(
                            text = stringResource(R.string.confirm),
                            size = size,
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.Check,
                            loading = loading,
                            enabled = !loading,
                            onClick = {
                                onConfirm(addresses[selected])
                            }
                        )
                    }
                }
            }
        }
}