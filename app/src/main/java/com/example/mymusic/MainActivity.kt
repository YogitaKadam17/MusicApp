package com.example.mymusic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mymusic.framework.bottommenu.NavRoute
import com.example.mymusic.framework.bottommenu.bottomNavItems
import com.example.mymusic.framework.home.HomeScreen
import com.example.mymusic.framework.library.LibraryScreen
import com.example.mymusic.framework.profile.ProfileScreen
import com.example.mymusic.framework.search.SearchScreen
import com.example.mymusic.framework.splashscreen.MainAppDestination
import com.example.mymusic.framework.splashscreen.SplashDestination
import com.example.mymusic.framework.splashscreen.AppSplashScreen
import com.example.mymusic.ui.theme.NetflixBlack
import com.example.mymusic.ui.theme.NetflixMuted
import com.example.mymusic.ui.theme.NetflixRed
import com.example.mymusic.ui.theme.NetflixSurfaceVariant
import com.example.mymusic.ui.theme.MyMusicTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.BLACK)
        )
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            MyMusicTheme {
                val rootNavController = rememberNavController()
                NavHost(
                    navController = rootNavController,
                    startDestination = SplashDestination.route,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(SplashDestination.route) {
                        AppSplashScreen(
                            onNavigateToMain = {
                                rootNavController.navigate(MainAppDestination.route) {
                                    popUpTo(SplashDestination.route) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable(MainAppDestination.route) {
                        MainTabsScaffold()
                    }
                }
            }
        }
    }
}

@Composable
private fun MainTabsScaffold() {
    val tabNavController = rememberNavController()
    val currentRoute = tabNavController.currentBackStackEntryAsState().value?.destination?.route
    val view = LocalView.current

    SideEffect {
        val window = (view.context as ComponentActivity).window
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = NetflixBlack,
        // Do not fold status-bar inset into content padding — HeaderSection already uses statusBarsPadding().
        // Including top safeDrawing here would double the top spacing for the home header.
        contentWindowInsets = WindowInsets.safeDrawing.only(
            WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom
        ),
        bottomBar = {
            NavigationBar(containerColor = NetflixSurfaceVariant) {
                bottomNavItems.forEach { item ->
                    val routeString = item.navRoute.route
                    val selected = currentRoute == routeString
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            tabNavController.navigate(routeString) {
                                popUpTo(tabNavController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                painter = painterResource(
                                    if (selected) item.selectedIconRes else item.unselectedIconRes
                                ),
                                contentDescription = item.label,
                                modifier = Modifier.size(22.dp),
                                tint = Color.Unspecified
                            )
                        },
                        label = { Text(item.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedTextColor = NetflixRed,
                            indicatorColor = Color.Transparent,
                            unselectedTextColor = NetflixMuted
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = tabNavController,
            startDestination = NavRoute.Home.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            composable(NavRoute.Home.route) { HomeScreen() }
            composable(NavRoute.Search.route) { SearchScreen() }
            composable(NavRoute.Library.route) { LibraryScreen() }
            composable(NavRoute.Profile.route) { ProfileScreen() }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainPreview() {
    MyMusicTheme {
        Text("My Music")
    }
}
