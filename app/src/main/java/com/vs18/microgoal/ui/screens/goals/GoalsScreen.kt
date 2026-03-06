package com.vs18.microgoal.ui.screens.goals

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.data.local.entity.GoalEntity
import com.vs18.microgoal.ui.components.GoalCard

@Composable
fun GoalsScreen(
    viewModel: GoalsListViewModel,
    onGoalClick: (Long) -> Unit,
    onDelete: (GoalEntity) -> Unit,
    onCreate: () -> Unit,
    onEdit: (Long) -> Unit
) {

    val goals by viewModel.goals.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Your goals",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onCreate,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create Goal")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (goals.isEmpty()) {

            Text(
                text = "You have no goals yet",
                style = MaterialTheme.typography.bodyLarge
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(goals) { goal ->

                    GoalCard(
                        goal = goal,
                        onClick = { onGoalClick(goal.id) },
                        onEdit = { onEdit(goal.id) },
                        onDelete = { onDelete(goal) }
                    )
                }
            }
        }
    }
}