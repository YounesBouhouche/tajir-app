package com.ybcoding.tajir.core.ui.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.ui.composables.IconContainer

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