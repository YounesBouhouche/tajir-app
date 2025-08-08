package com.ybcoding.tajir.main.ui.screens.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.core.domain.models.Rating
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.settings.ui.components.SettingsItem
import com.ybcoding.tajir.settings.ui.components.listItemShape

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun RatingsSheet(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    ratings: List<Rating>,
) {
    if (visible)
        ModalBottomSheet(
            onDismissRequest = onDismissRequest,
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            LazyColumn(
                contentPadding =
                    PaddingValues(16.dp, 8.dp, 16.dp, 0.dp)
                            + WindowInsets.navigationBars.asPaddingValues(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                itemsIndexed(ratings, { index, it -> it.id }) { index, it ->
                    SettingsItem(
                        headline = "Rated: ${it.rate}",
                        supporting = it.note,
                        shape = listItemShape(index, ratings.size)
                    )
                }
            }
        }
}