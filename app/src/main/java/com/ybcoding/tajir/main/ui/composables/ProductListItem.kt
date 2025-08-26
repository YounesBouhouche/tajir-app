package com.ybcoding.tajir.main.ui.composables

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.domain.models.ProductImage
import com.ybcoding.tajir.core.ui.composables.MyImage
import com.ybcoding.tajir.core.ui.theme.ExtendedTypography
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.core.util.getDiscountPercent
import com.ybcoding.tajir.core.util.getDiscountedPrice

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListItem(
    product: Product,
    modifier: Modifier = Modifier,
    background: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    shape: Shape = MaterialTheme.shapes.extraLarge,
    trailingContent: (@Composable () -> Unit)? = null,
    onClick: () -> Unit = {},
) {
    val hapticFeedback = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    // Extract promotion information from product using DiscountUtils
    val discountedPrice = product.getDiscountedPrice()
    val hasPromotion = discountedPrice != null
    val discountPercentage = if (hasPromotion) product.getDiscountPercent().toInt() else 0

    // Animation states
    val cardScale by animateFloatAsState(
        targetValue = if (isPressed) 0.98f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "card_scale"
    )

    ElevatedCard(
        onClick = {
            hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
            onClick()
        },
        modifier = modifier
            .fillMaxWidth()
            .height(140.dp)
            .scale(cardScale),
        colors = CardDefaults.elevatedCardColors(
            containerColor = background
        ),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 4.dp,
            pressedElevation = 8.dp,
            hoveredElevation = 6.dp
        ),
        shape = shape,
        interactionSource = interactionSource
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Product Image Section
            Box(
                modifier = Modifier
                    .size(116.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                val imageUrl = product.images.firstOrNull()?.url ?: ""
                MyImage(
                    model = imageUrl,
                    icon = Icons.Default.Sell,
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.25f)
                                ),
                                startY = 0f,
                                endY = Float.POSITIVE_INFINITY
                            )
                        )
                )
                if(hasPromotion)
                    ExpressivePromotionBadge(
                        discountPercentage = discountPercentage,
                        modifier = Modifier.align(Alignment.TopStart).padding(6.dp),
                    )
                product.rating?.let {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(6.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color(0xFFFFB000),
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = "%.1f".format(it),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Product Information Section
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top section - Title, Brand, Category
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Product Name
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    product.category?.let {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(100)
                        ) {
                            Text(
                                text = it.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(6.dp, 4.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ExpressiveHorizontalPriceSection(
                        currentPrice = discountedPrice ?: product.minPrice,
                        originalPrice = if (hasPromotion) product.maxPrice else null,
                        modifier = Modifier.weight(1f)
                    )
                    trailingContent?.invoke()
                }
            }
        }
    }
}

@Composable
private fun ExpressivePromotionBadge(
    discountPercentage: Int,
    modifier: Modifier = Modifier,
) {
    if (discountPercentage <= 0) return

    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.error,
        shape = MaterialTheme.shapes.extraLarge,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(6.dp, 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Icon(
                imageVector = Icons.Default.LocalOffer,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onError,
                modifier = Modifier.size(12.dp)
            )

            Text(
                text = "-$discountPercentage%",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onError
            )
        }
    }
}

@Composable
private fun ExpressiveHorizontalPriceSection(
    currentPrice: Float,
    originalPrice: Float?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        // Current Price
        Text(
            text = currentPrice.formatAsDZD(),
            style = ExtendedTypography.numberMedium,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        // Original Price (if discounted)
        if (originalPrice != null && originalPrice > currentPrice) {
            Text(
                text = originalPrice.formatAsDZD(),
                style = ExtendedTypography.numberSmall,
                textDecoration = TextDecoration.LineThrough,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductListItemPreview() {
    MaterialTheme {
        ProductListItem(
            product = Product(
                id = 1,
                name = "Premium Wireless Headphones with Active Noise Cancellation",
                description = "High quality headphones with noise cancellation",
                quantity = 10,
                minPrice = 20000f,
                maxPrice = 25000f,
                category = ProductCategory(1, "Electronics"),
                images = listOf(
                    ProductImage(1, "https://example.com/image.jpg", 1)
                ),
                variants = emptyList(),
                isFavourite = false,
                rating = 4.5f,
                ratings = emptyList()
            ),
            modifier = Modifier.padding(16.dp)
        )
    }
}
