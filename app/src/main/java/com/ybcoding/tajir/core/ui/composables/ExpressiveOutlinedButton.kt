package com.ybcoding.tajir.core.ui.composables

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ExpressiveOutlinedButton(
    text: String,
    size: Dp,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(size),
        contentPadding = ButtonDefaults.contentPaddingFor(size),
        enabled = enabled,
        shapes = ButtonDefaults.shapes()
    ) {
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