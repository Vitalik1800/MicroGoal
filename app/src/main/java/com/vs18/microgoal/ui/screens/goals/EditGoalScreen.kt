package com.vs18.microgoal.ui.screens.goals

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.data.local.entity.GoalEntity
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun EditGoalScreen(
    goal: GoalEntity,
    viewModel: GoalsListViewModel,
    onSave: () -> Unit
) {

    var title by remember { mutableStateOf(goal.name) }
    var amount by remember { mutableStateOf(goal.targetAmount.toString()) }

    var showDatePicker by remember { mutableStateOf(false) }
    var deadline by remember { mutableStateOf(goal.deadline) }

    val currency = viewModel.currency

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = goal.deadline
    )

    val formatter = remember {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Edit Goal",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        Card {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Goal title") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Target amount") },
                    prefix = { Text("$currency ") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = { showDatePicker = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    deadline?.let {
                        Text(
                            "Deadline: ${
                                formatter.format(Date(it))
                            }"
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {

                        val amountValue =
                            amount.toDoubleOrNull() ?: return@Button

                        viewModel.updateGoal(
                            goal.copy(
                                name = title,
                                targetAmount = amountValue,
                                deadline = deadline
                            )
                        )

                        onSave()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update Goal")
                }
            }
        }
    }

    if (showDatePicker) {

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },

            confirmButton = {
                Button(
                    onClick = {

                        deadline =
                            datePickerState.selectedDateMillis
                                ?: deadline

                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },

            dismissButton = {
                Button(
                    onClick = { showDatePicker = false }
                ) {
                    Text("Cancel")
                }
            }

        ) {

            DatePicker(state = datePickerState)

        }
    }
}