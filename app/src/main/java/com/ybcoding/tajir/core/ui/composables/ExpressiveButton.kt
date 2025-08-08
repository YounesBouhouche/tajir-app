package com.ybcoding.tajir.core.ui.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.LoadingIndicatorDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ExpressiveButton(
    text: String,
    size: Dp,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    loading: Boolean = false,
    enabled: Boolean = true,
    outlined: Boolean = false,
    colors: ButtonColors =
        if (outlined)
            ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.onSurface)
        else
            ButtonDefaults.buttonColors(),
    onClick: () -> Unit
) {
    if (outlined)
        OutlinedButton(
            onClick = onClick,
            modifier = modifier.heightIn(size),
            contentPadding = ButtonDefaults.contentPaddingFor(size),
            enabled = enabled,
            colors = colors,
            shapes = ButtonDefaults.shapesFor(size),
        ) {
            AnimatedContent(loading) {
                if (it)
                    Row {
                        LoadingIndicator(
                            Modifier.size(ButtonDefaults.iconSizeFor(size)),
                            color = ButtonDefaults.buttonColors().contentColor
                        )
                    }
                else {
                    Row {
                        icon?.let {
                            Icon(
                                icon,
                                contentDescription = null,
                                modifier = Modifier.size(ButtonDefaults.iconSizeFor(size)),
                            )
                            Spacer(Modifier.size(ButtonDefaults.iconSpacingFor(size)))
                        }
                        Text(
                            text = text,
                            style = ButtonDefaults.textStyleFor(size)
                        )
                    }
                }
            }
        }
    else
        Button(
            onClick = onClick,
            modifier = modifier.heightIn(size),
            contentPadding = ButtonDefaults.contentPaddingFor(size),
            enabled = enabled,
            colors = colors,
            shapes = ButtonDefaults.shapesFor(size),
        ) {
            AnimatedContent(loading) {
                if (it)
                    Row {
                        LoadingIndicator(
                            Modifier.size(ButtonDefaults.iconSizeFor(size)),
                            color = ButtonDefaults.buttonColors().contentColor
                        )
                    }
                else {
                    Row {
                        icon?.let {
                            Icon(
                                icon,
                                contentDescription = null,
                                modifier = Modifier.size(ButtonDefaults.iconSizeFor(size)),
                            )
                            Spacer(Modifier.size(ButtonDefaults.iconSpacingFor(size)))
                        }
                        Text(
                            text = text,
                            style = ButtonDefaults.textStyleFor(size)
                        )
                    }
                }
            }
        }
}