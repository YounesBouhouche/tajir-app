package com.ybcoding.tajir.core.ui.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun EmptyContainer(
    empty: Boolean,
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier,
    trailingContent: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    AnimatedContent(empty, modifier.fillMaxSize()) {
        if (it)
            IconContainer(
                icon = icon,
                text = text,
                modifier = Modifier.fillMaxSize(),
                trailingContent = trailingContent
            )
        else
            content()
    }
}