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
fun EditStageScreen(
    stage: StageEntity,
    viewModel: StagesViewModel,
    onSave: () -> Unit
) {

    var title by remember { mutableStateOf(stage.name) }
    var amount by remember { mutableStateOf(stage.amount.toString()) }
    var description by remember { mutableStateOf(stage.description ?: "") }

    var showDatePicker by remember { mutableStateOf(false) }
    var deadline by remember { mutableStateOf(stage.deadline) }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = stage.deadline
    )

    val scrollState = rememberScrollState()

    val dateFormatter = remember {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {

        Text(
            text = "Edit Stage",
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

                        val amountValue = amount.toDoubleOrNull() ?: stage.amount

                        viewModel.updateStage(
                            stage.copy(
                                name = title,
                                amount = amountValue,
                                description = description.ifBlank { null },
                                deadline = deadline
                            )
                        )

                        onSave()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update Stage")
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
                        deadline = datePickerState.selectedDateMillis ?: deadline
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