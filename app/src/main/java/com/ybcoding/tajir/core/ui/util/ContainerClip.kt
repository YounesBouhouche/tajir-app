package com.ybcoding.tajir.core.ui.util

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.ZeroCornerSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

@Composable
fun Modifier.containerClip(
    background: Color = MaterialTheme.colorScheme.surfaceContainerLowest,
    shape: CornerBasedShape = MaterialTheme.shapes.extraLarge,
) = shape.copy(bottomStart = ZeroCornerSize, bottomEnd = ZeroCornerSize).let {
    clip(it).background(background, it)
}
