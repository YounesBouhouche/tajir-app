package com.ybcoding.tajir.main.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ShimmerProductCard(modifier: Modifier = Modifier) {
    OutlinedCard({}, modifier) {
        ShimmerBox(Modifier.fillMaxWidth().aspectRatio(1f), CardDefaults.outlinedShape)
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ShimmerBox(Modifier.size(100.dp, 30.dp), RoundedCornerShape(100))
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ShimmerBox(
                    Modifier.size(30.dp),
                    RoundedCornerShape(100)
                )
                ShimmerBox(
                    Modifier.size(100.dp, 30.dp),
                    RoundedCornerShape(100)
                )
            }
            ShimmerBox(
                Modifier.size(100.dp, 40.dp),
                RoundedCornerShape(100)
            )
        }
    }
}
