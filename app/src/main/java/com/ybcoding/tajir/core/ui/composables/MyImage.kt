package com.ybcoding.tajir.core.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MyImage(
    model: Any?,
    icon: ImageVector?,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    background: Color = MaterialTheme.colorScheme.surfaceContainer,
    onError: ((AsyncImagePainter.State.Error) -> Unit)? = null,
    onSuccess: ((AsyncImagePainter.State.Success) -> Unit)? = null,
    onClick: (() -> Unit)? = null
) {
    SubcomposeAsyncImage(
        model = model,
        contentDescription = "",
        modifier = modifier
            .clip(shape)
            .background(background)
            .then(onClick?.let { Modifier.clickable(onClick = it) } ?: Modifier),
        contentScale = ContentScale.Crop,
        loading = {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                LoadingIndicator(Modifier.fillMaxSize(.5f))
            }
        },
        error = {
            icon?.let {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = it,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(.5f),
//                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        onError = onError,
        onSuccess = onSuccess
    )
}