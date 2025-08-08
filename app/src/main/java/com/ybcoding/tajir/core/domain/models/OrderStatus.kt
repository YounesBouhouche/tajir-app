package com.ybcoding.tajir.core.domain.models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Timer
import androidx.compose.ui.graphics.vector.ImageVector
import com.ybcoding.tajir.R

enum class OrderStatus(val icon: ImageVector, val stringResId: Int) {
    REQUESTED(Icons.AutoMirrored.Filled.Send, R.string.requested),
    PENDING(Icons.Default.Timer, R.string.pending),
    ACCEPTED(Icons.Default.Done, R.string.accepted),
    REJECTED(Icons.Default.Block, R.string.rejected),
    DELIVERED(Icons.Default.DeliveryDining, R.string.delivered),
    CANCELLED(Icons.Default.Cancel, R.string.cancelled);

    companion object {
        fun fromString(value: String): OrderStatus {
            return entries.find { it.name.equals(value, ignoreCase = true) }
                ?: throw IllegalArgumentException("Unknown OrderStatus: $value")
        }
    }
}