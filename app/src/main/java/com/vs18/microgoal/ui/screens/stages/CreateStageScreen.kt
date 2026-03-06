package com.vs18.microgoal.ui.screens.stages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.data.local.entity.StageEntity
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun CreateStageScreen(
    goalId: Long,
    viewModel: StagesViewModel,
    onSave: () -> Unit
) {

    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    var showDatePicker by remember { mutableStateOf(false) }
    var deadline by remember { mutableStateOf<Long?>(null) }

    val datePickerState = rememberDatePickerState()
    val scroll = rememberScrollState()

    val dateFormatter = remember {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(scroll)
    ) {

        Text(
            text = "Create Stage",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(16.dp))

        Card {

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Stage title") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                OutlinedButton(
                    onClick = { showDatePicker = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        deadline?.let {
                            "Deadline: ${dateFormatter.format(Date(it))}"
                        } ?: "Select deadline"
                    )
                }

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {

                        val amountValue = amount.toDoubleOrNull() ?: return@Button

                        val stage = StageEntity(
                            goalId = goalId,
                            name = title,
                            amount = amountValue,
                            deadline = deadline ?: System.currentTimeMillis(),
                            description = description.ifBlank { null },
                            completed = false
                        )

                        viewModel.createStage(stage)

                        onSave()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Create Stage")
                }
            }
        }
    }

    if (showDatePicker) {

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },

            confirmButton = {
                TextButton(
                    onClick = {
                        deadline = datePickerState.selectedDateMillis
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = { showDatePicker = false }
                ) {
                    Text("Cancel")
                }
            }

        ) {

            DatePicker(
                state = datePickerState
            )
        }
    }
}