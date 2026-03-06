package com.vs18.microgoal.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel
) {

    val currency by viewModel.currency.collectAsState()

    var localCurrency by remember(currency) {
        mutableStateOf(currency)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(32.dp))

        OutlinedTextField(
            value = localCurrency,
            onValueChange = {
                localCurrency = it.uppercase()
            },
            label = { Text("Default currency") },
            singleLine = true
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.updateCurrency(localCurrency)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "This currency will be used when creating goals.",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}