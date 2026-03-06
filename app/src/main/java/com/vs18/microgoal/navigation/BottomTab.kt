package com.vs18.microgoal.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomTab(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Home : BottomTab(Routes.HOME_LABEL, Routes.HOME, Icons.Default.Home)
    object Goals : BottomTab(Routes.GOALS_LABEL, Routes.GOALS, Icons.Default.List)
    object Stages : BottomTab(Routes.STAGES_LABEL, Routes.STAGES, Icons.Default.Check)
    object Analytics : BottomTab(Routes.ANALYTICS_LABEL, Routes.ANALYTICS, Icons.Default.BarChart)
    object Settings : BottomTab(Routes.SETTINGS_LABEL, Routes.SETTINGS, Icons.Default.Settings)
}