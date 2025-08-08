package com.ybcoding.tajir.core.ui.composables

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.core.domain.models.CartProduct

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CartProductListItem(
    cartProduct: CartProduct,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape,
    onQuantityChange: (Int, Int) -> Unit,
    loadingVariant: Int? = null,
    loading: Boolean = false,
    onRemove: (List<Int>) -> Unit = {},
    onClick: () -> Unit = {},
) {
    val angle by animateFloatAsState(if (expanded) 180f else 0f)
    val size by animateDpAsState(if (expanded) 100.dp else 60.dp)
    Column(
        modifier.fillMaxWidth().clip(shape),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Row(
            modifier = modifier
                .clip(MaterialTheme.shapes.small)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                .clickable(onClick = onClick)
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            MyImage(
                cartProduct.product.images.firstOrNull()?.url,
                Icons.Default.Category,
                Modifier.size(size),
                background = MaterialTheme.colorScheme.surfaceContainerHighest
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = cartProduct.product.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "$${cartProduct.price}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                AnimatedVisibility(expanded) {
                    Text(
                        text = "${cartProduct.variants.sumOf { it.quantity }} items",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            VerticalDivider(Modifier.fillMaxHeight(.5f), thickness = 2.dp)
            ExpressiveIconButton(
                Icons.Default.Delete,
                size = IconButtonDefaults.mediumIconSize,
                loading = loading,
                enabled = !loading,
                onClick = {
                    onRemove(cartProduct.variants.map { it.id })
                }
            )
            ExpressiveIconButton(
                Icons.Default.ExpandMore,
                size = IconButtonDefaults.mediumIconSize,
                onClick = { onExpandedChange(!expanded) },
                iconRotationAngle = angle
            )
        }
        AnimatedVisibility(expanded) {
            Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                cartProduct.variants.forEach { variant ->
                    val enabled = loadingVariant == null
                    val loading = loadingVariant?.let {
                        it == variant.id
                    } ?: false
                    Column(
                        Modifier
                            .clip(MaterialTheme.shapes.small)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                variant.name,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                "$${variant.price}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ExpressiveIconButton(
                                Icons.Default.Remove,
                                size = IconButtonDefaults.extraSmallIconSize,
                                enabled = enabled,
                            ) {
                                onQuantityChange(variant.id, variant.quantity - 1)
                            }
                            ExpressiveButton(
                                "${variant.quantity}",
                                ButtonDefaults.ExtraSmallContainerHeight,
                                outlined = true,
                                enabled = enabled,
                                loading = loading
                            ) {

                            }
                            ExpressiveIconButton(
                                Icons.Default.Add,
                                size = IconButtonDefaults.extraSmallIconSize,
                                enabled = enabled,
                            ) {
                                onQuantityChange(variant.id, variant.quantity + 1)
                            }
                        }

                    }
                }
            }
        }
    }
}