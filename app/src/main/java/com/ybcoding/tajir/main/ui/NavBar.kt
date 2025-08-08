package com.ybcoding.tajir.main.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ybcoding.tajir.main.ui.routes.Routes

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun NavBar(
    navController: NavController,
    cartItemsCount: Int,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    NavigationBar(modifier.fillMaxWidth()) {
        Routes.entries.forEach {
            val selected = currentRoute == it.destination::class.qualifiedName
            NavigationBarItem(
                selected,
                {
                    navController.navigate(it.destination) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                {
                    BadgedBox({
                        if (it == Routes.Cart)
                            androidx.compose.animation.AnimatedVisibility(
                                cartItemsCount > 0
                            ) {
                                Badge {
                                    Text("$cartItemsCount")
                                }
                            }
                    }) {
                        AnimatedContent(selected, label = "") { sel ->
                            if (sel)
                                Icon(it.selectedIcon, null)
                            else
                                Icon(it.unselectedIcon, null)
                        }
                    }
                },
                label = { Text(stringResource(it.title)) },
                alwaysShowLabel = false
            )
        }
    }
}