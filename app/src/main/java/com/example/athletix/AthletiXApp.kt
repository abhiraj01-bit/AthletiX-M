package com.example.athletix

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.athletix.feature.dashboard.DashboardScreen
import com.example.athletix.feature.onboarding.OnboardingScreen
import com.example.athletix.feature.emg.EMGScreen
import com.example.athletix.feature.leaderboard.LeaderboardScreen
import com.example.athletix.feature.profile.ProfileScreen
import com.example.athletix.feature.tests.TestInterfaceScreen
import com.example.athletix.feature.video.VideoAnalysisScreen
import com.example.athletix.feature.camera.CameraScreen

sealed class NavItem(val route: String, val labelRes: Int) {
    data object Dashboard : NavItem("dashboard", R.string.nav_dashboard)
    data object Tests : NavItem("tests", R.string.nav_tests)
    data object EMG : NavItem("emg", R.string.nav_emg)
    data object Leaderboard : NavItem("leaderboard", R.string.nav_leaderboard)
    data object Profile : NavItem("profile", R.string.nav_profile)
}

@Composable
fun AthletiXApp() {
    val navController = rememberNavController()
    val items = listOf(
        NavItem.Dashboard,
        NavItem.Tests,
        NavItem.EMG,
        NavItem.Leaderboard,
        NavItem.Profile
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                items.forEach { item ->
                    val selected = currentRoute == item.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            val icon = when (item) {
                                NavItem.Dashboard -> Icons.Filled.Home
                                NavItem.Tests -> Icons.Filled.BarChart
                                NavItem.EMG -> Icons.Filled.Favorite
                                NavItem.Leaderboard -> Icons.Filled.Leaderboard
                                NavItem.Profile -> Icons.Filled.Person
                            }
                            Icon(icon, contentDescription = null)
                        },
                        label = { Text(text = stringResource(item.labelRes)) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "onboarding",
            modifier = Modifier.fillMaxSize(),
        ) {
            composable("onboarding") {
                OnboardingScreen(onFinished = {
                    navController.navigate(NavItem.Dashboard.route) {
                        popUpTo("onboarding") { inclusive = true }
                    }
                })
            }
            composable(NavItem.Dashboard.route) { DashboardScreen(padding) }
            composable(NavItem.Tests.route) {
                TestInterfaceScreen(
                    padding,
                    onPicked = { testResId, uri ->
                        val safe = android.net.Uri.encode(uri.toString())
                        navController.navigate("analysis/$testResId/$safe")
                    },
                    onRecord = { testResId ->
                        navController.navigate("camera/$testResId")
                    }
                )
            }
            composable(NavItem.EMG.route) { EMGScreen(padding) }
            composable(NavItem.Leaderboard.route) { LeaderboardScreen(padding) }
            composable(NavItem.Profile.route) {
                ProfileScreen(padding = padding, onOpenAuth = { navController.navigate("auth") })
            }
            composable("analysis/{test}/{uri}") { backStack ->
                val testRes = backStack.arguments?.getString("test")?.toIntOrNull()
                val uri = backStack.arguments?.getString("uri")?.let { android.net.Uri.parse(android.net.Uri.decode(it)) }
                VideoAnalysisScreen(padding = padding, testResId = testRes, videoUri = uri)
            }
            composable("camera/{test}") { backStack ->
                val testRes = backStack.arguments?.getString("test")?.toIntOrNull()
                CameraScreen(padding = padding, testResId = testRes) { uri ->
                    val safe = android.net.Uri.encode(uri.toString())
                    val t = testRes ?: 0
                    navController.navigate("analysis/$t/$safe") { popUpTo(NavItem.Tests.route) }
                }
            }
            composable("auth") { com.example.athletix.feature.auth.AuthScreen(padding) }
        }
    }
}
