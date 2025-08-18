package com.ybcoding.tajir.core.ui.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.util.Resource
import soup.compose.material.motion.animation.materialSharedAxisZ

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun<D> ResourceContainer(
    resource: Resource<D>,
    modifier: Modifier = Modifier,
    successTransitionSpec:  AnimatedContentTransitionScope<Boolean>.() -> ContentTransform
        = { materialSharedAxisZ(true) },
    resourceTransitionSpec:  AnimatedContentTransitionScope<Resource<D>>.() -> ContentTransform
        = { materialSharedAxisZ(true) },
    idleContent: @Composable () -> Unit = {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                stringResource(R.string.no_data_available),
                Modifier.fillMaxWidth(),
                MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    },
    loadingContent: @Composable () -> Unit = {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            LoadingIndicator(Modifier.size(100.dp))
        }
    },
    errorContent: @Composable (Resource.Error) -> Unit = { error ->
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier.size(100.dp)
                    .clip(MaterialShapes.Cookie9Sided.toShape())
                    .background(MaterialTheme.colorScheme.surfaceContainerLow),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    error.error.icon,
                    null,
                    Modifier.fillMaxSize(.4f)
                )
            }
            Text(
                stringResource(error.error.messageRes),
                Modifier.fillMaxWidth(),
                MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                stringResource(error.error.messageRes),
                Modifier.fillMaxWidth(),
                MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    },
    content: @Composable (D) -> Unit,
) {
    AnimatedContent(
        resource is Resource.Success,
        modifier,
        successTransitionSpec
    ) { isSuccess ->
        if (isSuccess)
            (resource as? Resource.Success)?.data?.let { data ->
                content(data)
            }
        else {
            AnimatedContent(
                resource,
                modifier,
                resourceTransitionSpec
            ) {
                when(it) {
                    is Resource.Error -> errorContent(it)
                    Resource.Loading -> loadingContent()
                    else -> idleContent()
                }
            }
        }
    }
}