package com.ybcoding.tajir.main.ui.screens.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.Variant
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveOutlinedButton
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.theme.ExtendedTypography
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.core.util.getDiscountPercent
import com.ybcoding.tajir.core.util.isDiscountActive
import com.ybcoding.tajir.main.ui.models.UiVariant
import com.ybcoding.tajir.settings.ui.components.listItemShape
import kotlin.math.roundToInt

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
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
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
                            OutlinedCard(
                                modifier = Modifier
                                    .clip(listItemShape(index, variants.size))
                                    .fillMaxWidth()
                                    .selectable(
                                        selected = checked,
                                        onClick = callback,
                                        role = Role.Checkbox
                                    ),
                                colors = CardDefaults.outlinedCardColors(
                                    containerColor = if (checked)
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                    else
                                        MaterialTheme.colorScheme.surface,
                                    contentColor =
                                        if (checked)
                                            MaterialTheme.colorScheme.onPrimaryContainer
                                        else
                                            MaterialTheme.colorScheme.onSurface,
                                ),
                                border = if (checked)
                                    CardDefaults.outlinedCardBorder().copy(
                                        brush = SolidColor(MaterialTheme.colorScheme.primary),
                                        width = 2.dp
                                    )
                                else
                                    CardDefaults.outlinedCardBorder(),
                                elevation = CardDefaults.cardElevation(
                                    defaultElevation = if (checked) 4.dp else 1.dp
                                ),
                                shape = listItemShape(index, variants.size)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(20.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Checkbox(checked, onCheckedChange = { callback() })
                                    // Variant content
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = variant.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = if (checked) FontWeight.SemiBold else FontWeight.Medium,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )

                                        if (variant.isDiscountActive())
                                            Text(
                                                "Save ${variant.getDiscountPercent().roundToInt()}%",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.primary,
                                            )
                                    }

                                    // Price section with improved styling
                                    Column(
                                        horizontalAlignment = Alignment.End,
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        if (variant.isDiscountActive()) {
                                            Text(
                                                text = variant.price.formatAsDZD(),
                                                style = ExtendedTypography.numberSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                textDecoration = TextDecoration.LineThrough,
                                                fontWeight = FontWeight.Normal
                                            )
                                        }
                                        Text(
                                            text = (if (variant.isDiscountActive())
                                                variant.promotedPrice ?: variant.price
                                            else
                                                variant.price).formatAsDZD(),
                                            style = ExtendedTypography.numberMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = if (checked)
                                                MaterialTheme.colorScheme.onPrimaryContainer
                                            else if (variant.isDiscountActive())
                                                MaterialTheme.colorScheme.primary
                                            else
                                                MaterialTheme.colorScheme.onSurface
                                        )
                                    }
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