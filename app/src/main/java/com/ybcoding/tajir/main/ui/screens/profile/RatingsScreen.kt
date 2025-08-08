package com.ybcoding.tajir.main.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.composables.EmptyContainer
import com.ybcoding.tajir.core.ui.composables.ExpressiveIconButton
import com.ybcoding.tajir.core.ui.composables.MyImage
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.util.containerClip
import com.ybcoding.tajir.settings.ui.components.listItemShape
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun RatingsScreen(
    modifier: Modifier = Modifier,
    onOpenProduct: (Int) -> Unit
) {
    val viewModel = koinViewModel<RatingsViewModel>()
    val ratings by viewModel.state.collectAsState()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    ResourceContainer(ratings, modifier) { ratings ->
        EmptyContainer(
            ratings.isEmpty(),
            Icons.Default.Star,
            stringResource(R.string.your_ratings_will_show_up_here),
        ) {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(stringResource(R.string.ratings))
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        )
                    )
                },
                modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Column(Modifier.fillMaxSize().padding(it)) {
                    LazyColumn(
                        modifier = Modifier.containerClip(MaterialTheme.colorScheme.surface).fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        itemsIndexed(ratings, { index, it -> it.id }) { index, rating ->
                            Row(Modifier
                                .clip(
                                    listItemShape(
                                        index,
                                        ratings.size,
                                        true
                                    )
                                )
                                .clickable(onClick = { onOpenProduct(rating.product.id) })
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                                .padding(24.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                MyImage(
                                    rating.product.images.firstOrNull()?.url,
                                    Icons.Default.Sell,
                                    Modifier.size(80.dp)
                                )
                                Column(
                                    Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Text(
                                        rating.product.name,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    Row(
                                        Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        repeat(rating.rate.roundToInt()) {
                                            Icon(
                                                Icons.Default.Star,
                                                null,
                                                Modifier.width(40.dp).aspectRatio(1f).weight(1f, false),
                                                MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                                ExpressiveIconButton(
                                    icon = Icons.Default.Edit,
                                    size = IconButtonDefaults.mediumIconSize,
                                    colors = IconButtonDefaults.filledTonalIconButtonColors(),
                                    widthOption = IconButtonDefaults.IconButtonWidthOption.Wide
                                ) {

                                }
                            }
                        }
                    }
                }
            }
        }
    }
}