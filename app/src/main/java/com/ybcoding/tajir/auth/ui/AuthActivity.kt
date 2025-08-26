package com.ybcoding.tajir.auth.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.ui.composables.ExpressiveButton
import com.ybcoding.tajir.core.ui.composables.IconContainer
import com.ybcoding.tajir.core.ui.theme.AppTheme
import com.ybcoding.tajir.core.ui.theme.SetSystemBarColors
import com.ybcoding.tajir.core.ui.util.CollectEvents
import com.ybcoding.tajir.core.ui.util.Event
import com.ybcoding.tajir.main.ui.MainActivity
import com.ybcoding.tajir.main.ui.composables.LoadingContainer
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

class AuthActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3ExpressiveApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SetSystemBarColors()
            val viewModel = koinViewModel<AuthViewModel>()
            val state by viewModel.state.collectAsState()
            val navController = rememberNavController()
            val snackBarHostState = remember { SnackbarHostState() }
            val scope = rememberCoroutineScope()
            CollectEvents {
                when(it) {
                    Event.LaunchMainActivity -> {
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    }

                    is Event.ShowAuthMessage -> {
                        scope.launch {
                            snackBarHostState.currentSnackbarData?.dismiss()
                            snackBarHostState.showSnackbar(message = getString(it.message))
                        }
                    }
                    else -> return@CollectEvents
                }
            }
            AppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = {
                        SnackbarHost(hostState = snackBarHostState)
                    },
                    contentWindowInsets = WindowInsets(0, 0, 0, 0)
                ) {
                    LoadingContainer(state.isLoading) {
                        AnimatedContent(state.connectionError) { error ->
                            if (error)
                                IconContainer(
                                    Icons.Default.WifiOff,
                                    Modifier.fillMaxSize(),
                                    title = stringResource(R.string.no_internet_connection),
                                ) {
                                    ExpressiveButton(
                                        stringResource(R.string.retry),
                                        ButtonDefaults.LargeContainerHeight
                                    ) {
                                        viewModel.onAction(Action.Authenticate)
                                    }
                                }
                            else
                                NavHost(
                                    navController = navController,
                                    startDestination = NavRoutes.WelcomeScreen,
                                    enterTransition = { fadeIn() },
                                    exitTransition = { fadeOut() },
                                    modifier = Modifier.fillMaxSize().padding(it),
                                ) {
                                    composable<NavRoutes.WelcomeScreen> {
                                        OnboardingScreen {
                                            navController.navigate(NavRoutes.FormScreen)
                                        }
                                    }
                                    composable<NavRoutes.FormScreen> {
                                        FormScreen(state, viewModel::onAction)
                                    }
                                }
                        }
                    }
                }
            }
        }
    }
}