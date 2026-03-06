package com.vs18.microgoal.navigation

sealed class Screen(val route: String) {
    object Preloader : Screen(Routes.PRELOADER)
    object Onboarding : Screen(Routes.ONBOARDING)
    object Main : Screen(Routes.MAIN)
}