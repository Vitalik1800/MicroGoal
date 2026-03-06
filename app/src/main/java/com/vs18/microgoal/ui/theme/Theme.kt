package com.vs18.microgoal.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


@Composable
fun MicroGoalTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = lightColorScheme(
        primary = PrimaryAccent,
        secondary = SecondaryAccent,
        background = Background,
        surface = Surface,
        onPrimary = Color.White,
        onSecondary = Color.Black,
        onBackground = Color.Black,
        onSurface = Color.Black
    )


    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}