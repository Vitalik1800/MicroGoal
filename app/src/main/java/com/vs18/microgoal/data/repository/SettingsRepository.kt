package com.vs18.microgoal.data.repository

import com.vs18.microgoal.data.settings.SettingsDataStore
import kotlinx.coroutines.flow.Flow

class SettingsRepository(
    private val dataStore: SettingsDataStore
) {

    val currency: Flow<String> = dataStore.currencyFlow

    suspend fun saveCurrency(currency: String) {
        dataStore.saveCurrency(currency)
    }
}