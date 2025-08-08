package com.ybcoding.tajir.main.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.domain.models.ProductImage
import com.ybcoding.tajir.core.domain.models.Variant
import com.ybcoding.tajir.core.ui.composables.MyImage
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.core.util.getDiscountPercent
import com.ybcoding.tajir.core.util.getDiscountedPrice
import com.ybcoding.tajir.core.util.isDiscountActive
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    val discountedPrice = product.getDiscountedPrice()
    OutlinedCard(onClick, modifier) {
        Box(Modifier.fillMaxWidth().aspectRatio(1f)) {
            MyImage(
                product.images.firstOrNull()?.url,
                Icons.Default.Sell,
                Modifier.fillMaxSize(),
                shape = CardDefaults.outlinedShape
            )
            product.getDiscountPercent().takeIf { it > 0 }?.let { discount ->
                AssistChip(
                    modifier = Modifier.align(Alignment.TopEnd).padding(10.dp, 6.dp),
                    onClick = {},
                    label = {
                        Text("-${discount.roundToInt()}%")
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    )
                )
            }
            product.category?.let { category ->
                AssistChip(
                    modifier = Modifier.align(Alignment.BottomStart).padding(10.dp, 6.dp),
                    onClick = {},
                    leadingIcon = {
                        Icon(
                            category.icon,
                            null,
                            Modifier.size(AssistChipDefaults.IconSize)
                        )
                    },
                    label = {
                        Text(stringResource(category.label))
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    )
                )
            }
        }
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                product.name,
                modifier = Modifier.fillMaxWidth(),
                maxLines = 1,
                softWrap = true,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Medium
                )
            )
            Column(
                Modifier.align(Alignment.End),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                discountedPrice?.let {
                    Text(
                        product.minPrice.formatAsDZD(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textDecoration = TextDecoration.LineThrough,
                        maxLines = 1
                    )
                }
                Text(
                    (discountedPrice ?: product.minPrice).formatAsDZD(),
                    textAlign = TextAlign.End,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                )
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
            category = ProductCategory.ELECTRONICS,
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

