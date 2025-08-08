package com.ybcoding.tajir.main.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveIconButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveOutlinedButton
import com.ybcoding.tajir.core.ui.composables.MyTextField
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.main.domain.models.Country

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AddShippingAddressBottomSheet(
    state: UiState,
    onAction: (ShippingAddressAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val size = ButtonDefaults.MediumContainerHeight
    if (state.visible)
        ModalBottomSheet(
            modifier = modifier,
            onDismissRequest = {
                onAction(ShippingAddressAction.HideSheet)
            },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            LazyColumn(
                contentPadding =
                    PaddingValues(16.dp, 8.dp, 16.dp, 0.dp)
                            + WindowInsets.navigationBars.asPaddingValues(),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ExposedDropdownMenuBox(
                            state.suggestions.isNotEmpty(),
                            {
                                onAction(ShippingAddressAction.SelectSuggestion(null))
                            },
                            modifier = Modifier.weight(1f),
                        ) {
                            OutlinedTextField(
                                value = state.address.streetAddress,
                                onValueChange = {
                                    onAction(ShippingAddressAction.SetAddress(state.address.copy(streetAddress = it)))
                                    onAction(ShippingAddressAction.ShowSuggestions)
                                },
                                label = {
                                    Text(stringResource(R.string.street_address))
                                },
                                modifier = Modifier.fillMaxWidth().menuAnchor(
                                    ExposedDropdownMenuAnchorType.PrimaryEditable
                                ),
                                enabled = !state.loading
                            )
                            ExposedDropdownMenu(
                                modifier = Modifier.heightIn(max = 280.dp),
                                expanded = state.suggestions.isNotEmpty(),
                                onDismissRequest = { onAction(ShippingAddressAction.SelectSuggestion(null)) },
                            ) {
                                state.suggestions.forEachIndexed { index, it ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                "$it",
                                                style = MaterialTheme.typography.bodyLarge
                                            )
                                        },
                                        onClick = {
                                            onAction(ShippingAddressAction.SelectSuggestion(index))
                                        },
                                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                                    )
                                }
                            }
                        }
                        ExpressiveIconButton(
                            icon = Icons.Default.MyLocation,
                            size = IconButtonDefaults.mediumIconSize,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(),
                            widthOption = IconButtonDefaults.IconButtonWidthOption.Wide,
                            enabled = !state.loading,
                            onClick = {

                            }
                        )
                    }
                }
                item {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        MyTextField(
                            value = state.address.city,
                            onValueChange = {
                                onAction(ShippingAddressAction.SetAddress(state.address.copy(city = it)))
                            },
                            label = stringResource(R.string.city),
                            modifier = Modifier.weight(1f),
                            enabled = !state.loading,
                        )
                        MyTextField(
                            value = state.address.zipCode,
                            onValueChange = {
                                onAction(ShippingAddressAction.SetAddress(state.address.copy(zipCode = it)))
                            },
                            label = stringResource(R.string.zipCode),
                            modifier = Modifier.weight(1f),
                            enabled = !state.loading,
                        )
                    }
                }
                item {
                    MyTextField(
                        value = state.address.state,
                        onValueChange = {
                            onAction(ShippingAddressAction.SetAddress(state.address.copy(state = it)))
                        },
                        label = stringResource(R.string.state),
                        enabled = !state.loading,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item {
                    ExposedDropdownMenuBox(
                        expanded,
                        { expanded = it },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                            value = state.address.country,
                            onValueChange = {},
                            readOnly = true,
                            singleLine = true,
                            label = { Text(stringResource(R.string.country)) },
                            leadingIcon = Country.entries.firstOrNull {
                                state.address.country.uppercase() == it.name
                            }?.let { country ->
                                {
                                    Text(
                                        country.flag,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                                           },
                            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                            enabled = !state.loading,
                        )
                        ExposedDropdownMenu(
                            modifier = Modifier.heightIn(max = 280.dp),
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                        ) {
                            Country.entries.forEach {
                                DropdownMenuItem(
                                    leadingIcon = {
                                        Text(
                                            it.flag,
                                            style = MaterialTheme.typography.bodyLarge
                                        )
                                    },
                                    text = {
                                        Text(
                                            it.name,
                                            style = MaterialTheme.typography.bodyLarge
                                        )
                                           },
                                    onClick = {
                                        onAction(ShippingAddressAction.SetAddress(state.address.copy(country = it.name)))
                                        expanded = false
                                    },
                                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                                )
                            }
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
                            enabled = !state.loading,
                            onClick = {
                                onAction(ShippingAddressAction.HideSheet)
                            }
                        )
                        ExpressiveButton(
                            text = stringResource(R.string.confirm),
                            size = size,
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.Check,
                            enabled = !state.loading,
                            loading = state.loading,
                            onClick = {
                                onAction(ShippingAddressAction.Confirm)
                            }
                        )
                    }
                }
            }
        }
}