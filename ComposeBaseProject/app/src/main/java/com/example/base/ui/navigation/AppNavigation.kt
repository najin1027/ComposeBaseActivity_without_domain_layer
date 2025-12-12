package com.example.base.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.base.feature.main.presentation.MainScreen
import com.example.base.feature.splash.presentation.SplashScreen
import com.example.base.ui.navigation.AppRoute.MAIN
import com.example.base.ui.navigation.AppRoute.SETTING
import com.example.base.ui.navigation.AppRoute.SPLASH

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SPLASH
    ) {
        composable(SPLASH) {
            SplashScreen(onNavigateToMain = {
                navController.navigate(MAIN) {
                    popUpTo(SPLASH) {
                        inclusive = true
                    }
                }
            })
        }
        composable(route = MAIN) {
            MainScreen()
        }
        composable(SETTING) {
//            SettingsScreen()
        }
    }
}

object AppRoute {
    const val SPLASH = "splash"
    const val MAIN = "main"
    const val SETTING = "settings"
}