package com.ybcoding.tajir.main.ui.screens.home

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.ui.composables.Header
import com.ybcoding.tajir.main.ui.composables.ProductCard
import com.ybcoding.tajir.main.ui.composables.ShimmerProductCard

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun LazyListScope.productsRow(
    products: Resource<List<Product>>,
    header: Pair<Int, ImageVector>? = null,
    onProductClick: (Product) -> Unit
) {
    header?.let {
        item {
            Header(it.first, it.second, products is Resource.Loading)
        }
    }
    item {
        Box(Modifier.fillMaxWidth(), propagateMinConstraints = true) {
            ResourceContainer(
                products,
                Modifier.fillMaxWidth(),
                successTransitionSpec = { fadeIn() togetherWith fadeOut() },
                resourceTransitionSpec = { fadeIn() togetherWith fadeOut() },
                loadingContent = {
                    LazyRow(
                        Modifier.fillMaxWidth().padding(bottom = 24.dp).heightIn(min = 200.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(10) { product ->
                            ShimmerProductCard(Modifier.width(250.dp).animateItem())
                        }
                    }
                }
            ) {
                LazyRow(
                    Modifier.fillMaxWidth().padding(bottom = 24.dp).heightIn(min = 200.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(it, { item -> item.id }) { product ->
                        ProductCard(product, Modifier.width(250.dp).animateItem()) {
                            onProductClick(product)
                        }
                    }
                }
            }
        }
    }
}