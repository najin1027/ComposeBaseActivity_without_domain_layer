package com.example.base.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.base.feature.splash.presentation.SplashRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashRoute(
                onFinished = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true } // 스택에서 스플래시 제거
                    }
                }
            )
        }
        composable("home") {
//            HomeScreen()
        }
        composable("settings") {
//            SettingsScreen()
        }
    }
}