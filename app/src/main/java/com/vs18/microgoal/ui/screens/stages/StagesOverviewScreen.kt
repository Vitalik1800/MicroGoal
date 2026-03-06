package com.vs18.microgoal.ui.screens.stages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.ui.components.StageItem

@Composable
fun StagesOverviewScreen(
    viewModel: StagesViewModel
) {

    val stages by viewModel.stages.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "All stages",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (stages.isEmpty()) {

            Text(
                text = "No stages yet",
                style = MaterialTheme.typography.bodyLarge
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(stages) { stage ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {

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
                            onEdit = { }
                        )
                    }
                }
            }
        }
    }
}