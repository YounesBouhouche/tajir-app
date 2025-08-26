package com.ybcoding.tajir.core.ui.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.CartProduct
import com.ybcoding.tajir.core.ui.theme.ExtendedTypography
import com.ybcoding.tajir.core.util.formatAsDZD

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
    val size by animateDpAsState(if (expanded) 100.dp else 60.dp)
    val state = rememberSwipeToDismissBoxState()
    val confirmed = state.targetValue != SwipeToDismissBoxValue.Settled
    val background by animateColorAsState(
        if (expanded) MaterialTheme.colorScheme.surfaceContainerHigh
        else MaterialTheme.colorScheme.surfaceContainerLow
    )
    SwipeToDismissBox(
        onDismiss = {
            if (it == SwipeToDismissBoxValue.EndToStart)
                onRemove(cartProduct.variants.map { it.id })
        },
        enableDismissFromEndToStart = !loading,
        enableDismissFromStartToEnd = false,
        gesturesEnabled = !loading,
        state = state,
        backgroundContent = {
            Column(
                Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.End
            ) {
                Box(
                    Modifier
                        .padding(start = 16.dp)
                        .clip(shape)
                        .background(
                            if (state.targetValue != SwipeToDismissBoxValue.Settled)
                                MaterialTheme.colorScheme.errorContainer
                            else
                                MaterialTheme.colorScheme.surfaceContainerLow
                        )
                        .fillMaxHeight()
                        .fillMaxWidth(state.progress),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Delete,
                        null,
                        Modifier.size(32.dp),
                        tint =
                            if (confirmed) MaterialTheme.colorScheme.onErrorContainer
                            else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    ) {
        Column(
            modifier
                .fillMaxWidth()
                .clip(shape),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Column(
                modifier = modifier
                    .clip(MaterialTheme.shapes.small)
                    .background(background)
                    .clickable(onClick = { onExpandedChange(!expanded) })
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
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
                            text = pluralStringResource(
                                R.plurals.items,
                                cartProduct.variants.sumOf { it.quantity },
                                cartProduct.variants.sumOf { it.quantity },
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        AnimatedVisibility(expanded) {
                            Text(
                                text = cartProduct.price.formatAsDZD(),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                AnimatedVisibility(expanded) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        ExpressiveButton(
                            text = null,
                            size = ButtonDefaults.MediumContainerHeight,
                            icon = Icons.Default.Call,
                            outlined = true,
                            onClick = {}
                        )
                        ExpressiveButton(
                            text = stringResource(R.string.go_to_product),
                            size = ButtonDefaults.MediumContainerHeight,
                            modifier = Modifier.weight(1f),
                            icon = Icons.AutoMirrored.Filled.OpenInNew,
                            colors = ButtonDefaults.filledTonalButtonColors(),
                            onClick = onClick
                        )
                    }
                }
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
                                .background(background)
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
                                    variant.price.formatAsDZD(),
                                    style = ExtendedTypography.numberSmall,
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
                                    {
                                        AnimatedContent(
                                            variant.quantity,
                                            transitionSpec = {
                                                if (initialState < targetState)
                                                    slideInVertically { height -> height } togetherWith
                                                            slideOutVertically { height -> -height }
                                                else
                                                    slideInVertically { height -> -height } togetherWith
                                                            slideOutVertically { height -> height }
                                            }
                                        ) {
                                            Text("$it")
                                        }
                                    },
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
}