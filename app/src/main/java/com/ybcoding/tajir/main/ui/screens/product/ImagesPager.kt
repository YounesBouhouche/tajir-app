package com.ybcoding.tajir.main.ui.screens.product

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.ybcoding.tajir.core.ui.composables.MyImage

@Composable
fun ImagesPager(
    images: List<Any>,
    state: PagerState,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    HorizontalPager(
        state,
        modifier,
    ) { index ->
        images.getOrNull(index)?.let { image ->
            MyImage(
                images.firstOrNull(),
                icon,
                Modifier.fillMaxSize()
            )
        }
    }
}