package com.vs18.microgoal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vs18.microgoal.navigation.Screen
import com.vs18.microgoal.ui.screens.main.MainScreen
import com.vs18.microgoal.ui.screens.onboarding.OnboardingScreen
import com.vs18.microgoal.ui.screens.preloader.PreloaderScreen
import com.vs18.microgoal.ui.theme.MicroGoalTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MicroGoalTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Screen.Preloader.route
                ) {

                    composable(Screen.Preloader.route) {
                        PreloaderScreen {
                            navController.navigate(Screen.Onboarding.route) {
                                popUpTo(Screen.Preloader.route) { inclusive = true }
                            }
                        }
                    }

                    composable(Screen.Onboarding.route) {
                        OnboardingScreen {
                            navController.navigate(Screen.Main.route) {
                                popUpTo(Screen.Onboarding.route) { inclusive = true }
                            }
                        }
                    }

                    composable(Screen.Main.route) {
                        MainScreen()
                    }
                }
            }
        }
    }
}