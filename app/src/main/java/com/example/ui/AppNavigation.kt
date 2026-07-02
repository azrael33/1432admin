package com.example.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.data.MockRepository
import com.example.ui.screens.AdminLoginSelectionScreen
import com.example.ui.screens.CreatorLoginScreen
import com.example.ui.screens.AdminLoginScreen
import com.example.ui.screens.ProfileSetupScreen
import com.example.ui.screens.MainScreen
import com.example.ui.screens.SplashScreen

@Composable
fun AppNavigation(repository: MockRepository, onChangeTheme: (Int) -> Unit) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController)
        }
        composable("admin_login_selection") {
            AdminLoginSelectionScreen(navController)
        }
        composable("creator_login") {
            CreatorLoginScreen(repository, navController)
        }
        composable("admin_login") {
            AdminLoginScreen(repository, navController)
        }
        composable("profile_setup") {
            ProfileSetupScreen(repository, navController)
        }
        composable("main") {
            MainScreen(repository, onChangeTheme)
        }
    }
}
