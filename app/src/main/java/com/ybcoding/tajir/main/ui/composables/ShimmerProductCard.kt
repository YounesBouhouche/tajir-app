package com.ybcoding.tajir.main.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ShimmerProductCard(modifier: Modifier = Modifier) {
    OutlinedCard({}, modifier) {
        ShimmerBox(Modifier.fillMaxWidth().aspectRatio(.85f), CardDefaults.outlinedShape)
        Column(
            Modifier.padding(16.dp).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ShimmerBox(Modifier.size(100.dp, 30.dp), RoundedCornerShape(100))
            ShimmerBox(
                Modifier.size(160.dp, 50.dp).align(Alignment.End),
                RoundedCornerShape(100)
            )
        }
    }
}
