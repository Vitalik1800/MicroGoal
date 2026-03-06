package com.vs18.microgoal.ui.screens.goals

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.ui.components.StageItem
import com.vs18.microgoal.ui.screens.stages.StagesViewModel

@Composable
fun GoalDetailScreen(
    goalId: Long,
    viewModel: StagesViewModel,
    onCreateStage: (Long) -> Unit,
    onEditStage: (Long) -> Unit
) {

    val stages by viewModel.stages.collectAsState()

    LaunchedEffect(goalId) {
        viewModel.observeStages(goalId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Goal stages",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { onCreateStage(goalId) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add stage")
        }

        Spacer(Modifier.height(16.dp))

        if (stages.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(24.dp)
                ) {

                    Text(
                        text = "No stages yet",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Create stages to break your goal into smaller steps."
                    )
                }
            }

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(stages) { stage ->

                    Card {

                        StageItem(
                            stage = stage,

                            onCheckedChange = {
                                viewModel.updateStage(
                                    stage.copy(completed = it)
                                )
                            },

                            onDelete = {
                                viewModel.deleteStage(stage)
                            },

                            onEdit = {
                                onEditStage(stage.id)
                            }
                        )
                    }
                }
            }
        }
    }
}