package com.vs18.microgoal.ui.screens.analytics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.Alignment
import com.vs18.microgoal.data.local.entity.StageEntity

@Composable
fun AnalyticsScreen(
    stages: List<StageEntity>
) {

    val progress = stages
        .groupBy { it.goalId }
        .map { entry ->
            val total = entry.value.sumOf { it.amount }
            val done = entry.value.filter { it.completed }.sumOf { it.amount }
            if (total == 0.0) 0f else (done / total).toFloat()
        }

    val avgProgress = if (progress.isNotEmpty())
        progress.average() * 100
    else 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Analytics",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Average progress: ${avgProgress.toInt()}%",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Goals Progress",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(20.dp))

                if (progress.isEmpty()) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No data yet")
                    }

                } else {

                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    ) {

                        val space = size.width / (progress.size + 1)
                        val barWidth = 36f

                        progress.forEachIndexed { index, value ->

                            val barHeight = size.height * value

                            drawLine(
                                color = Color(0xFF4CAF50),
                                start = Offset(
                                    x = space * (index + 1),
                                    y = size.height
                                ),
                                end = Offset(
                                    x = space * (index + 1),
                                    y = size.height - barHeight
                                ),
                                strokeWidth = barWidth,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Each bar represents progress for a goal.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}