package com.ybcoding.tajir.main.ui.screens.profile

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.exclude
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AllInbox
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.ui.composables.ExpressiveIconButton
import com.ybcoding.tajir.core.ui.composables.MyImage
import com.ybcoding.tajir.core.ui.composables.plus
import com.ybcoding.tajir.core.ui.theme.AppTheme
import com.ybcoding.tajir.core.ui.util.containerClip
import com.ybcoding.tajir.main.ui.Action
import com.ybcoding.tajir.main.ui.routes.NavRoutes
import com.ybcoding.tajir.settings.ui.SettingsActivity
import com.ybcoding.tajir.settings.ui.components.SettingsItem
import com.ybcoding.tajir.settings.ui.components.SettingsList
import com.ybcoding.tajir.settings.ui.components.listItemShape
import com.ybcoding.tajir.settings.ui.util.SettingData

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProfileScreen(
    user: User,
    userImageLoading: Boolean,
    onAction: (Action) -> Unit,
    modifier: Modifier = Modifier,
    onNavigate: (NavRoutes) -> Unit,
    onBack: () -> Unit = {},
) {
    val context = LocalContext.current
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    val shape = MaterialShapes.Cookie9Sided.toShape()
    val background = MaterialTheme.colorScheme.surfaceContainer
    val photoPicker =
        rememberLauncherForActivityResult(
            contract = PickVisualMedia(),
            onResult = {
                it?.let { onAction(Action.SetUserImage(it)) }
            },
        )
    Scaffold(
        modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    ExpressiveIconButton(
                        Icons.AutoMirrored.Default.ArrowBack,
                        size = IconButtonDefaults.mediumIconSize,
                        onClick = onBack
                    )
                },
                scrollBehavior = scrollBehavior
            )
        },
        contentWindowInsets = ScaffoldDefaults.contentWindowInsets.exclude(WindowInsets.navigationBars)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = it + PaddingValues(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp),
        ) {
            item {
                Column(
                    Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AnimatedContent(userImageLoading) { loading ->
                        if (loading)
                            Box(
                                Modifier
                                    .clip(shape)
                                    .background(background)
                                    .fillMaxWidth(.5f)
                                    .aspectRatio(1f),
                                contentAlignment = Alignment.Center
                            ) {
                                LoadingIndicator(Modifier.fillMaxSize(.5f))
                            }
                        else
                            MyImage(
                                model = user.image,
                                icon = Icons.Default.Person,
                                modifier = Modifier
                                    .fillMaxWidth(.5f)
                                    .aspectRatio(1f),
                                shape = shape,
                                background = background,
                            ) {
                                photoPicker.launch(
                                    PickVisualMediaRequest(PickVisualMedia.ImageOnly)
                                )
                            }
                    }
                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.headlineLarge,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = user.email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                    Row(
                        Modifier
                            .padding(horizontal = 32.dp)
                            .padding(top = 16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
                    ) {
                        ProfileButton(
                            text = stringResource(R.string.edit),
                            icon = Icons.Default.Edit,
                            modifier = Modifier.weight(1f),
                            onClick = { }
                        )
                        ProfileButton(
                            text = stringResource(R.string.settings),
                            icon = Icons.Default.Settings,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                context.startActivity(
                                    Intent(
                                        context,
                                        SettingsActivity::class.java
                                    )
                                )
                            },
                        )
                        ProfileButton(
                            text = stringResource(R.string.logout),
                            icon = Icons.AutoMirrored.Filled.Logout,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                onAction(Action.Logout)
                            }
                        )
                    }
                }
            }
            item {
                Column(
                    Modifier
                        .containerClip()
                        .padding(16.dp)
                        .navigationBarsPadding()
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    SettingsList(R.string.shopping) {
                        SettingsItem(
                            data = SettingData(
                                headline = R.string.history,
                                icon = Icons.Default.History,
                                onClick = {
                                    onNavigate(NavRoutes.History)
                                }
                            ),
                            shape = listItemShape(0, 3)
                        )
                        SettingsItem(
                            data = SettingData(
                                headline = R.string.favorites,
                                icon = Icons.Default.Favorite,
                            ),
                            shape = listItemShape(1, 3)
                        )
                        SettingsItem(
                            data = SettingData(
                                headline = R.string.ratings,
                                icon = Icons.Default.Star,
                                onClick = {
                                    onNavigate(NavRoutes.Ratings)
                                }
                            ),
                            shape = listItemShape(2, 3)
                        )
                    }
                    SettingsList(R.string.orders) {
                        SettingsItem(
                            data = SettingData(
                                headline = R.string.my_orders,
                                icon = Icons.Default.AllInbox,
                                onClick = {
                                    onNavigate(NavRoutes.Orders)
                                }
                            ),
                            shape = listItemShape(0, 1)
                        )
                    }
                    SettingsList(R.string.addresses) {
                        SettingsItem(
                            data = SettingData(
                                headline = R.string.shipping_addresses,
                                icon = Icons.Default.LocalShipping,
                                onClick = {
                                    onNavigate(NavRoutes.ShippingAddresses)
                                }
                            ),
                            shape = listItemShape(0, 2)
                        )
                        SettingsItem(
                            data = SettingData(
                                headline = R.string.billing_addresses,
                                icon = Icons.Default.CreditCard,
                            ),
                            shape = listItemShape(1, 2)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProfileButton(
    text: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    colors: IconButtonColors = IconButtonDefaults.filledTonalIconButtonColors(),
    onClick: () -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ExpressiveIconButton(
            icon = icon,
            size = IconButtonDefaults.mediumIconSize,
            colors = colors,
            widthOption = IconButtonDefaults.IconButtonWidthOption.Wide,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            onClick = onClick
        )
        Text(
            text,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview
@Composable
private fun ProfileScreenPreview() {
    AppTheme {
        ProfileScreen(
            user = User(
                id = 1,
                name = "John Doe",
                email = "example@domain.com",
                image = ""
            ),
            userImageLoading = false,
            onAction = { },
            onNavigate = {},
        )
    }
}