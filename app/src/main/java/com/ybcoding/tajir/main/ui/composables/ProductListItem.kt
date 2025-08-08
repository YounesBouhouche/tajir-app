package com.ybcoding.tajir.main.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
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
import com.ybcoding.tajir.core.util.getDiscountedPrice

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProductListItem(
    product: Product,
    modifier: Modifier = Modifier,
    background: Color = MaterialTheme.colorScheme.surfaceContainer,
    shape: Shape = MaterialTheme.shapes.large,
    trailingContent: (@Composable () -> Unit)? = null,
    onClick: () -> Unit = {},
) {
    Column(
        modifier
            .clip(shape)
            .background(background)
            .clickable(onClick = onClick)
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MyImage(
                product.images.firstOrNull()?.url,
                Icons.Default.Sell,
                Modifier.size(80.dp),
                background = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = MaterialTheme.shapes.large,
            )
            Column(Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    product.getDiscountedPrice()?.let {
                        Text(
                            text = product.minPrice.formatAsDZD(),
                            style = MaterialTheme.typography.bodyMedium,
                            textDecoration = TextDecoration.LineThrough,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Text(
                        text = (product.getDiscountedPrice() ?: product.minPrice).formatAsDZD(),
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
            }
        }
        trailingContent?.let {
            HorizontalDivider(Modifier.fillMaxWidth())
            it()
        }
    }
}

@Preview
@Composable
private fun ProductListItemPreview() {
    ProductListItem(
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

