package com.vs18.microgoal.ui.screens.preloader

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.vs18.microgoal.ui.theme.PrimaryAccent
import com.vs18.microgoal.ui.theme.SecondaryAccent
import kotlinx.coroutines.delay
import com.vs18.microgoal.R

@Composable
fun PreloaderScreen(onFinished: () -> Unit) {

    val infiniteTransition = rememberInfiniteTransition()
    val animatedFloat = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000),
            repeatMode = RepeatMode.Reverse
        )
    )

    LaunchedEffect(Unit) {
        delay(1500)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        PrimaryAccent,
                        SecondaryAccent
                    ),
                    start = Offset(0f, animatedFloat.value),
                    end = Offset(animatedFloat.value, 0f)
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = stringResource(R.string.micro_goal_planner),
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}