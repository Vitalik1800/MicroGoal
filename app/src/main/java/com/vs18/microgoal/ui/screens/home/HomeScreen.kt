package com.vs18.microgoal.ui.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.ui.components.GoalCard
import com.vs18.microgoal.ui.screens.goals.GoalsListViewModel

@Composable
fun HomeScreen(
    viewModel: GoalsListViewModel,
    onGoalClick: (Long) -> Unit
) {

    val goals by viewModel.goals.collectAsState()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            text = "Your goals",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        if (goals.isEmpty()) {

            Column {
                Text(
                    text = "No goals yet",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Create your first goal in the Goals tab",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

        } else {

            LazyColumn(
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(goals, key = { it.id }) { goal ->

                    GoalCard(
                        goal = goal,
                        onClick = { onGoalClick(goal.id) }
                    )

                    Spacer(Modifier.height(12.dp))
                }
            }

        }
    }
}