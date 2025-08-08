package com.ybcoding.tajir.auth.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.ZeroCornerSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OnboardingScreen(modifier: Modifier = Modifier, onClick: () -> Unit) {
    val size = ButtonDefaults.MediumContainerHeight
    Surface(modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.fillMaxSize().weight(1f)) {
                Image(
                    painter = painterResource(id = R.drawable.ic_onboarding_welcome),
                    contentDescription = "Welcome illustration",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(240.dp)
                )
            }
            Surface(
                Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = MaterialTheme.shapes.extraLarge.copy(
                    bottomStart = ZeroCornerSize,
                    bottomEnd = ZeroCornerSize,
                ),
            ) {
                Column(
                    Modifier
                        .padding(32.dp)
                        .navigationBarsPadding()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.Bottom),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        stringResource(R.string.welcome_title),
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 36.sp,
                        ),
                    )
                    Text(
                        stringResource(R.string.welcome_text),
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    ExpressiveButton(
                        text = "Get Started",
                        icon = Icons.AutoMirrored.Default.ArrowForward,
                        onClick = onClick,
                        size = size,
                        modifier = Modifier.padding(top = 32.dp),
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun OnboardingScreenPreview() {
    AppTheme {
        OnboardingScreen {
            // Handle click
        }
    }
}