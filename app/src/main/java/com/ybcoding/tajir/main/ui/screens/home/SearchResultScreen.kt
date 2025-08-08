package com.ybcoding.tajir.main.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.composables.EmptyContainer
import com.ybcoding.tajir.core.ui.composables.ResourceContainer
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.util.containerClip
import com.ybcoding.tajir.main.ui.SearchState
import com.ybcoding.tajir.main.ui.composables.ProductListItem
import com.ybcoding.tajir.settings.ui.components.listItemShape

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchResultScreen(
    state: SearchState,
    modifier: Modifier = Modifier,
    onOpenProduct: (Int) -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    ResourceContainer(state.result, modifier) { products ->
        EmptyContainer(
            products.isEmpty(),
            Icons.Default.Search,
            stringResource(R.string.no_results),
        ) {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(stringResource(R.string.results))
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        )
                    )
                },
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                contentWindowInsets = ScaffoldDefaults.contentWindowInsets.exclude(WindowInsets.navigationBars)
            ) {
                Column(Modifier.fillMaxSize().padding(it)) {
                    LazyColumn(
                        modifier = Modifier.containerClip(MaterialTheme.colorScheme.surface).fillMaxSize(),
                        contentPadding = PaddingValues(16.dp) + WindowInsets.navigationBars.asPaddingValues(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        itemsIndexed(products, { index, it -> it.id }) { index, product ->
                            ProductListItem(
                                product,
                                shape = listItemShape(index, products.size)
                            ) {
                                onOpenProduct(product.id)
                            }
                        }
                    }
                }
            }
        }
    }
}