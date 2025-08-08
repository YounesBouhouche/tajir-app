package com.ybcoding.tajir.main.ui.screens.product

import android.graphics.drawable.BitmapDrawable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.StarRate
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.kmpalette.rememberPaletteState
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.ExpressiveIconButton
import com.ybcoding.tajir.core.ui.composables.MyImage
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.theme.AppTheme
import com.ybcoding.tajir.main.ui.models.UiVariant
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProductScreen(
    id: Int,
    back: () -> Unit,
    modifier: Modifier = Modifier,
    onAddToCart: (List<UiVariant>) -> Unit
) {
    val viewModel = koinViewModel<ProductViewModel>()
    val product by viewModel.product.collectAsState()
    val selectedVariants by viewModel.selectedVariants.collectAsState()
    val isFavoriteLoading by viewModel.isFavoriteLoading.collectAsState()
    val paletteState = rememberPaletteState()
    val scope = rememberCoroutineScope()
    var variantsSheetVisible by remember { mutableStateOf(false) }
    var ratingsSheetVisible by remember { mutableStateOf(false) }
    LaunchedEffect(id) {
        viewModel.getProduct(id)
    }
    AppTheme(paletteState.palette) {
        Surface(modifier.fillMaxSize()) {
            ResourceContainer(product, Modifier.fillMaxSize()) { product ->
                val pagerState = rememberPagerState { maxOf(product.images.size, 1) }
                Column(
                    Modifier.systemBarsPadding().padding(16.dp).fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    Box(
                        Modifier.clip(MaterialTheme.shapes.extraLarge)
                            .fillMaxSize()
                            .weight(1f)
                    ) {
                        HorizontalPager(
                            pagerState,
                            Modifier.fillMaxSize(),
                            pageSpacing = 16.dp
                        ) { page ->
                            product.images.getOrNull(page)?.let { image ->
                                MyImage(
                                    image.url,
                                    Icons.Default.Sell,
                                    Modifier.fillMaxSize(),
                                    shape = MaterialTheme.shapes.extraLarge,
                                    background = MaterialTheme.colorScheme.surfaceContainerLow,
                                    onSuccess = {
                                        (it.result.drawable as? BitmapDrawable)?.let { drawable ->
                                            scope.launch {
                                                paletteState.generate(drawable.bitmap.asImageBitmap())
                                            }
                                        }
                                    }
                                )
                            } ?: Box(
                                Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.Sell,
                                    null,
                                    modifier = Modifier.fillMaxSize(.5f),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        ExpressiveIconButton(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            Modifier.align(Alignment.TopStart).padding(24.dp),
                            colors = IconButtonDefaults.filledTonalIconButtonColors(),
                            size = IconButtonDefaults.mediumIconSize,
                            onClick = back
                        )
                        ExpressiveIconButton(
                            Icons.Default.Share,
                            Modifier.align(Alignment.TopEnd).padding(24.dp),
                            colors = IconButtonDefaults.filledTonalIconButtonColors(),
                            size = IconButtonDefaults.mediumIconSize
                        ) {

                        }
                        product.rating?.let {
                            ExpressiveButton(
                                "$it",
                                ButtonDefaults.MediumContainerHeight,
                                Modifier.align(Alignment.BottomStart).padding(24.dp),
                                icon = Icons.Default.StarRate,
                                colors = ButtonDefaults.filledTonalButtonColors(),
                            ) {
                                ratingsSheetVisible = true
                            }
                        }
                    }
                    Column(Modifier
                        .clip(MaterialTheme.shapes.extraLarge)
                        .background(MaterialTheme.colorScheme.surfaceContainer)
                        .padding(24.dp)
                        .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    product.name,
                                    style = MaterialTheme.typography.headlineMedium,
                                    modifier = Modifier.fillMaxWidth(),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            ExpressiveIconButton(
                                if (product.isFavourite) Icons.Default.Favorite
                                else Icons.Default.FavoriteBorder,
                                size = IconButtonDefaults.mediumIconSize,
                                colors = IconButtonDefaults.filledTonalIconButtonColors(),
                                loading = isFavoriteLoading,
                                enabled = !isFavoriteLoading,
                            ) {
                                viewModel.setFavorite(id, !product.isFavourite)
                            }
                        }
                        Text(
                            product.description,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            softWrap = true,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                        ExpressiveButton(
                            text = stringResource(R.string.add_to_cart),
                            icon = Icons.Default.AddShoppingCart,
                            size = ButtonDefaults.LargeContainerHeight,
                        ) {
                            variantsSheetVisible = true
                        }
                    }
                }
                VariantsSheet(
                    variantsSheetVisible,
                    { variantsSheetVisible = false },
                    product.variants,
                    selectedVariants,
                    viewModel::selectVariants,
                    {
                        onAddToCart(selectedVariants)
                    }
                )
                RatingsSheet(
                    ratingsSheetVisible,
                    { ratingsSheetVisible = false },
                    product.ratings,
                )
            }
        }
    }
}