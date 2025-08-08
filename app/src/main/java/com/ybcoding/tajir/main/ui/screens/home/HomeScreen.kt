package com.ybcoding.tajir.main.ui.screens.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExpandedFullScreenSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopSearchBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.util.containerClip
import com.ybcoding.tajir.main.domain.ProductQueryType
import com.ybcoding.tajir.main.ui.Action
import com.ybcoding.tajir.main.ui.SearchAction
import com.ybcoding.tajir.main.ui.SearchState
import com.ybcoding.tajir.main.ui.UiState
import com.ybcoding.tajir.main.ui.screens.home.productsRow
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class
)
@Composable
fun HomeScreen(
    uiState: UiState,
    onAction: (Action) -> Unit,
    onSearchEvent: (SearchAction) -> Unit,
    modifier: Modifier = Modifier,
    onProductClick: (Product) -> Unit,
) {
    val searchBarState = rememberSearchBarState()
    val textFieldState = rememberTextFieldState()
    val size = ButtonDefaults.MediumContainerHeight
    val pullToRefreshState = rememberPullToRefreshState()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    PullToRefreshBox(
        false,
        {
            onAction(Action.Refresh(ProductQueryType.entries))
        },
        modifier = modifier,
        state = pullToRefreshState,
        indicator = {
            IndicatorBox(
                state = pullToRefreshState,
                isRefreshing = false,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .size(60.dp),
                threshold = 120.dp
            ) {
                ContainedLoadingIndicator(
                    progress = { pullToRefreshState.distanceFraction },
                    modifier = Modifier.size(60.dp),
                    polygons = listOf(MaterialShapes.Pill, MaterialShapes.Sunny)
                )
            }
        },
    ) {
        Scaffold(
            topBar = {
                SearchScreen(
                    searchBarState,
                    textFieldState,
                    onSearchEvent,
                )
            },
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            contentWindowInsets = ScaffoldDefaults.contentWindowInsets.exclude(WindowInsets.navigationBars),
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(it + PaddingValues(top = 6.dp)),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                LazyColumn(
                    Modifier
                        .containerClip(MaterialTheme.colorScheme.surface)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    productsRow(
                        uiState.recommended,
                        R.string.for_you to Icons.Default.Person,
                        onProductClick
                    )
                    stickyHeader {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = MaterialTheme.shapes.extraLarge,
                            modifier = Modifier.padding(8.dp)
                        ) {
                            LazyRow(
                                Modifier.fillMaxWidth(),
                                contentPadding = PaddingValues(16.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                itemsIndexed(ProductCategory.entries) { index, category ->
                                    ToggleButton(
                                        checked = uiState.category == category,
                                        onCheckedChange = {
                                            onAction(Action.SelectCategory(category))
                                        },
                                        shapes =
                                            when (index) {
                                                0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                                ProductCategory.entries.lastIndex ->
                                                    ButtonGroupDefaults.connectedTrailingButtonShapes()
                                                else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                                            },
                                        modifier = Modifier
                                            .heightIn(size)
                                            .semantics { role = Role.RadioButton },
                                        contentPadding = ButtonDefaults.contentPaddingFor(size),
                                        colors = ToggleButtonDefaults.toggleButtonColors(
                                            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                                        )
                                    ) {
                                        Icon(
                                            category.icon,
                                            contentDescription = "Localized description",
                                            modifier = Modifier.size(ButtonDefaults.iconSizeFor(size)),
                                        )
                                        Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
                                        Text(
                                            stringResource(category.label),
                                            style = ButtonDefaults.textStyleFor(size)
                                        )
                                    }
                                }
                            }
                        }
                    }
                    productsRow(
                        uiState.newest,
                        R.string.newest_products to Icons.Default.Today,
                        onProductClick
                    )
                    productsRow(
                        uiState.popular,
                        R.string.popular_products to Icons.AutoMirrored.Filled.TrendingUp,
                        onProductClick
                    )
                }
            }
        }
    }
    //SearchScreen(searchState, onSearchAction)
}