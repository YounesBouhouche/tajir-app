package com.ybcoding.tajir.main.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ybcoding.tajir.auth.ui.AuthActivity
import com.ybcoding.tajir.core.ui.theme.AppTheme
import com.ybcoding.tajir.core.ui.theme.SetSystemBarColors
import com.ybcoding.tajir.core.ui.util.CollectEvents
import com.ybcoding.tajir.core.ui.util.Event
import com.ybcoding.tajir.core.ui.util.Resource
import com.ybcoding.tajir.main.ui.routes.NavRoutes
import com.ybcoding.tajir.main.ui.routes.Routes
import kotlinx.coroutines.flow.map
import org.koin.compose.viewmodel.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SetSystemBarColors()
            val viewModel = koinViewModel<MainViewModel>()
            val cartViewModel = koinViewModel<CartViewModel>()
            val cartItemsCount by cartViewModel.cart.map {
                (it as? Resource.Success)?.data?.products?.size ?: 0
            }.collectAsState(0)
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route
            val navigationBarVisible =
                currentRoute?.let { route ->
                    Routes.entries.map { it.destination::class.qualifiedName }.contains(route)
                            && (route != NavRoutes.Profile::class.qualifiedName)
                } ?: true
            CollectEvents {
                when(it) {
                    Event.LaunchAuthActivity -> {
                        startActivity(
                            Intent(
                                this@MainActivity,
                                AuthActivity::class.java
                            ).apply {
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            }
                        )
                        finish()
                    }
                    else -> return@CollectEvents
                }
            }
            AppTheme {
                Surface(Modifier.fillMaxSize()) {
                    Column(Modifier.fillMaxSize()) {
                        NavigationScreen(
                            navController,
                            viewModel,
                            cartViewModel,
                            Modifier.fillMaxSize().weight(1f)
                        )
                        AnimatedVisibility(navigationBarVisible) {
                            NavBar(
                                navController,
                                cartItemsCount,
                            )
                        }
                    }
                }
            }
        }
    }
}