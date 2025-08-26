package com.ybcoding.tajir.main.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.domain.models.ProductImage
import com.ybcoding.tajir.core.domain.models.Variant
import com.ybcoding.tajir.core.ui.composables.MyImage
import com.ybcoding.tajir.core.ui.theme.ExtendedTypography
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.core.util.getDiscountPercent
import com.ybcoding.tajir.core.util.getDiscountedPrice
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    val discountedPrice = product.getDiscountedPrice()
    val hasDiscount = product.getDiscountPercent() > 0

    ElevatedCard(
        onClick = onClick,
        modifier = modifier,
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 8.dp,
            hoveredElevation = 4.dp
        ),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
        )
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(0.85f) // Slightly taller for better proportions
        ) {
            // Product Image
            MyImage(
                product.images.firstOrNull()?.url,
                Icons.Default.Sell,
                Modifier.fillMaxSize(),
                shape = CardDefaults.elevatedShape,
                background = MaterialTheme.colorScheme.surfaceVariant
            )

            // Discount Badge - More prominent design
            product.getDiscountPercent().takeIf { it > 0 }?.let { discount ->
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    shadowElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            Icons.Default.LocalOffer,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Text(
                            "${discount.roundToInt()}%",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }

            // Category Chip - Refined design
            product.category?.let { category ->
                SuggestionChip(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp),
                    onClick = {},
                    label = {
                        Text(
                            category.label,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    colors = SuggestionChipDefaults.suggestionChipColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.9f),
                        labelColor = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
        }

        // Content Section with improved spacing and typography
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Product Name with better typography hierarchy
            Text(
                text = product.name,
                modifier = Modifier.fillMaxWidth(),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = MaterialTheme.typography.titleMedium.lineHeight * 1.1
                ),
                color = MaterialTheme.colorScheme.onSurface
            )

            // Price Section with improved layout
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.align(Alignment.End)
            ) {
                // Optional: Add a small "from" indicator if there's a price range
                if (product.minPrice != product.maxPrice) {
                    Text(
                        text = "from",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    // Original price (if discounted)
                    if (hasDiscount) {
                        Text(
                            text = product.minPrice.formatAsDZD(),
                            style = ExtendedTypography.numberMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textDecoration = TextDecoration.LineThrough
                        )
                    }

                    // Current/Discounted price
                    Text(
                        text = (discountedPrice ?: product.minPrice).formatAsDZD(),
                        style = ExtendedTypography.numberLarge,
                        color = if (hasDiscount)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun ProductCarPreview() {
    ProductCard(
        Product(
            id = 1,
            name = "Sample Product",
            description = "This is a sample product description that is quite long to test text overflow.",
            minPrice = 3498f,
            maxPrice = 9485f,
            images = listOf(
                ProductImage(
                    id = 1,
                    url = "https://example.com/sample-product.jpg",
                    order = 1,
                ),
                ProductImage(
                    id = 2,
                    url = "https://example.com/sample-product-2.jpg",
                    order = 2,
                ),
                ProductImage(
                    id = 3,
                    url = "https://example.com/sample-product-3.jpg",
                    order = 3,
                )
            ),
            quantity = 340943,
            category = ProductCategory(1, "Electronics"),
            variants = listOf(
                Variant(
                    id = 1,
                    name = "Sample Variant",
                    quantity = 10,
                    price = 404f,
                ),
                Variant(
                    id = 2,
                    name = "Another Variant",
                    quantity = 5,
                    price = 954f,
                )
            ),
            ratings = emptyList(),
        ),
    )
}

@Preview(name = "Product with Promotion")
@Composable
private fun ProductCardPromotionPreview() {
    ProductCard(
        Product(
            id = 2,
            name = "Premium Gaming Headset with RGB Lighting",
            description = "High-quality wireless gaming headset with surround sound and customizable RGB lighting effects.",
            minPrice = 15999f, // This should be the discounted price
            maxPrice = 15999f,
            images = listOf(
                ProductImage(
                    id = 4,
                    url = "https://example.com/gaming-headset.jpg",
                    order = 1,
                ),
                ProductImage(
                    id = 5,
                    url = "https://example.com/gaming-headset-2.jpg",
                    order = 2,
                )
            ),
            quantity = 150,
            category = ProductCategory(2, "Gaming"),
            variants = listOf(
                Variant(
                    id = 3,
                    name = "Black Edition",
                    quantity = 75,
                    price = 15999f, // Original price
                    promotedPrice = 11999f, // 25% discount (15999 * 0.75)
                    promotedPriceEnd = null // Will be active based on your isDiscountActive logic
                ),
                Variant(
                    id = 4,
                    name = "White Edition",
                    quantity = 75,
                    price = 15999f, // Original price
                    promotedPrice = 11999f, // 25% discount
                    promotedPriceEnd = null
                )
            ),
            ratings = emptyList(),
            isFavourite = false,
            rating = 4.5f
        ),
    )
}
