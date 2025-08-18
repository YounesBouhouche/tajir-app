package com.ybcoding.tajir.main.ui.screens.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExpandedFullScreenSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopSearchBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.util.formatAsDZD
import com.ybcoding.tajir.main.ui.SearchAction
import com.ybcoding.tajir.settings.ui.components.SettingsList
import com.ybcoding.tajir.settings.ui.components.listItemShape
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    categories: List<ProductCategory>,
    selectedCategories: List<ProductCategory>,
    state: SearchBarState,
    textFieldState: TextFieldState,
    onAction: (SearchAction) -> Unit
) {
    val scope = rememberCoroutineScope()
    var value by remember { mutableStateOf(0f..10000f) }
    val inputField =
        @Composable {
            SearchBarDefaults.InputField(
                searchBarState = state,
                textFieldState = textFieldState,
                onSearch = {
                    onAction(SearchAction.Search(it))
                    scope.launch {
                        state.animateToCollapsed()
                        textFieldState.clearText()
                    }
                },
                placeholder = { Text("Search...") },
                leadingIcon = {
                    IconButton(
                        onClick = {
                            scope.launch {
                                if (state.currentValue == SearchBarValue.Expanded)
                                    state.animateToCollapsed()
                                else
                                    state.animateToExpanded()
                            }
                        }
                    ) {
                        AnimatedContent(state.currentValue == SearchBarValue.Expanded) {
                            Icon(
                                if (it) Icons.AutoMirrored.Default.ArrowBack
                                else Icons.Default.Search,
                                null
                            )
                        }
                    }
                }
            )
        }
    TopSearchBar(
        state = state,
        inputField = inputField,
        colors = SearchBarDefaults.colors(containerColor = Color.Transparent)
    )
    ExpandedFullScreenSearchBar(
        state = state,
        inputField = inputField,
        windowInsets = { SearchBarDefaults.fullScreenWindowInsets.exclude(WindowInsets.navigationBars) }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.verticalScroll(rememberScrollState()).padding(
                PaddingValues(16.dp) + WindowInsets.navigationBars.asPaddingValues()
            ).fillMaxSize()
        ) {
            SettingsList(R.string.categories) {
                FlowRow(Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selectedCategories.isEmpty(),
                        {
                            onAction(SearchAction.SetCategories(emptyList()))
                        },
                        {
                            Text(stringResource(R.string.all))
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            labelColor = MaterialTheme.colorScheme.onSurface,
                            iconColor = MaterialTheme.colorScheme.primary
                        )
                    )
                    categories.forEachIndexed { index, category ->
                        FilterChip(
                            selectedCategories.contains(category),
                            {
                                onAction(SearchAction.SetCategories(
                                    if (selectedCategories.contains(category)) {
                                        selectedCategories - category
                                    } else {
                                        selectedCategories + category
                                    }
                                ))
                            },
                            {
                                Text(category.label)
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                labelColor = MaterialTheme.colorScheme.onSurface,
                                iconColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                }
            }
            SettingsList(R.string.price) {
                Row(Modifier.clip(listItemShape(0, 2))
                    .background(MaterialTheme.colorScheme.surfaceContainer)
                    .padding(16.dp)
                ) {
                    RangeSlider(
                        value,
                        { value = it },
                        Modifier.fillMaxWidth(),
                        valueRange = 0f..10000f,
                        onValueChangeFinished = {
                            onAction(SearchAction.SetRange(value))
                        }
                    )
                }
                Row(Modifier.clip(listItemShape(1, 2))
                    .background(MaterialTheme.colorScheme.surfaceContainer)
                    .padding(16.dp)
                    .fillMaxWidth(),
                    Arrangement.SpaceBetween
                ) {
                    Text(
                        "From: ${value.start.formatAsDZD()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "To: ${value.endInclusive.formatAsDZD()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}