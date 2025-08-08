package com.ybcoding.tajir.main.ui.screens.product

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.Variant
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveOutlinedButton
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.theme.AppTheme
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.core.util.isDiscountActive
import com.ybcoding.tajir.main.ui.models.UiVariant
import com.ybcoding.tajir.settings.ui.components.SettingsItem
import com.ybcoding.tajir.settings.ui.components.SettingsList
import com.ybcoding.tajir.settings.ui.components.listItemShape

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun VariantsSheet(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    variants: List<Variant>,
    selectedUiVariants: List<UiVariant>,
    onVariantsChange: (List<UiVariant>) -> Unit,
    onConfirm: () -> Unit
) {
    val selectedIds = selectedUiVariants.map { it.id }
    val size = ButtonDefaults.MediumContainerHeight
    if (visible)
        ModalBottomSheet(
            onDismissRequest = onDismissRequest,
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
                    Text(
                        stringResource(R.string.select_variant),
                        Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleLargeEmphasized
                    )
                }
                item {
                    SettingsList(null) {
                        variants.forEachIndexed { index, variant ->
                            val checked = variant.id in selectedIds
                            val callback = {
                                if (checked) {
                                    onVariantsChange(
                                        selectedUiVariants.filter { it.id != variant.id }
                                    )
                                } else {
                                    onVariantsChange(
                                        selectedUiVariants + UiVariant(
                                            variant.id,
                                            1,
                                        )
                                    )
                                }
                            }
                            Row(Modifier.clip(listItemShape(index, variants.size))
                                .background(MaterialTheme.colorScheme.surface)
                                .clickable(onClick = callback)
                                .padding(16.dp, 24.dp, 24.dp, 24.dp)
                                .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Checkbox(checked, { callback() })
                                Text(
                                    variant.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 2,
                                    softWrap = true,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    if (variant.isDiscountActive())
                                        Text(
                                            variant.price.formatAsDZD(),
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textDecoration = TextDecoration.LineThrough,
                                            maxLines = 1
                                        )
                                    Text(
                                        (if (variant.isDiscountActive()) variant.promotedPrice
                                            ?: variant.price
                                        else variant.price).formatAsDZD(),
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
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
                            onClick = onDismissRequest
                        )
                        ExpressiveButton(
                            text = stringResource(R.string.confirm),
                            size = size,
                            modifier = Modifier.weight(1f),
                            icon = Icons.Default.Check,
                            enabled = selectedUiVariants.isNotEmpty(),
                            onClick = {
                                onDismissRequest()
                                onConfirm()
                            }
                        )
                    }
                }
            }
        }
}