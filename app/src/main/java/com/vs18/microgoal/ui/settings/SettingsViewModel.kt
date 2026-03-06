package com.vs18.microgoal.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vs18.microgoal.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: SettingsRepository
) : ViewModel() {

    val currency: StateFlow<String> =
        repository.currency
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                "USD"
            )

    fun updateCurrency(currency: String) {
        viewModelScope.launch {
            repository.saveCurrency(currency)
        }
    }
}