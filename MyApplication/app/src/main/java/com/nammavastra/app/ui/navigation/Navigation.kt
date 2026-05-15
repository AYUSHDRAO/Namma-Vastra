package com.nammavastra.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nammavastra.app.ui.screens.HomeScreen
import com.nammavastra.app.ui.screens.LoomGalleryScreen
import com.nammavastra.app.ui.screens.MaterialCostingScreen
import com.nammavastra.app.ui.screens.SplashScreen
import com.nammavastra.app.ui.screens.TrendBoardScreen
import com.nammavastra.app.ui.screens.WeaverStoryScreen

sealed class Route(val value: String) {
    data object Splash : Route("splash")
    data object Home : Route("home")
    data object Trends : Route("trends")
    data object Gallery : Route("gallery")
    data object Costing : Route("costing")
    data object Story : Route("story")
}

@Composable
fun NammaVastraNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry = navController.currentBackStackEntryAsState().value
    val currentDestination = navBackStackEntry?.destination

    val bottomItems = listOf(
        Route.Home to Pair("Home", Icons.Outlined.Home),
        Route.Trends to Pair("Trend Board", Icons.Outlined.TrendingUp),
        Route.Gallery to Pair("Loom Gallery", Icons.Outlined.PhotoLibrary),
        Route.Costing to Pair("Costing", Icons.Outlined.Calculate),
        Route.Story to Pair("Story", Icons.Outlined.Info)
    )

    val topLevelRoutes = bottomItems.map { it.first.value }.toSet()
    val showBottomBar = currentDestination?.route != Route.Splash.value

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomItems.forEach { (route, meta) ->
                        NavigationBarItem(
                            selected = currentDestination?.hierarchy?.any { it.route == route.value } == true,
                            onClick = {
                                navController.navigate(route.value) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            label = { Text(meta.first) },
                            icon = { Icon(meta.second, contentDescription = null) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = Route.Splash.value) {
            composable(Route.Splash.value) {
                SplashScreen {
                    navController.navigate(Route.Home.value) {
                        popUpTo(Route.Splash.value) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            composable(Route.Home.value) {
                HomeScreen(innerPadding) { route ->
                    if (route in topLevelRoutes) {
                        navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            }
            composable(Route.Trends.value) { TrendBoardScreen(innerPadding, hiltViewModel()) }
            composable(Route.Gallery.value) { LoomGalleryScreen(innerPadding, hiltViewModel()) }
            composable(Route.Costing.value) { MaterialCostingScreen(innerPadding) }
            composable(Route.Story.value) { WeaverStoryScreen(innerPadding) }
        }
    }
}
