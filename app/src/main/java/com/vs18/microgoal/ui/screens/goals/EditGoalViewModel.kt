package com.vs18.microgoal.ui.screens.goals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vs18.microgoal.data.local.entity.GoalEntity
import com.vs18.microgoal.data.repository.GoalRepository
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId

class EditGoalViewModel(
    private val repository: GoalRepository
) : ViewModel() {

    var state = EditGoalState()
        private set

    fun updateTitle(value: String) {
        state = state.copy(title = value)
    }

    fun updateAmount(value: String) {
        state = state.copy(amount = value)
    }

    fun updateCurrency(value: String) {
        state = state.copy(currency = value)
    }

    fun updateDeadLine(value: LocalDate) {
        state = state.copy(deadLine = value)
    }

    fun save() {
        val amount = state.amount.toDoubleOrNull()

        if (state.title.length < 2) {
            state = state.copy(error = "Title too short")
            return
        }

        if (amount == null || amount <= 0) {
            state = state.copy(error = "Invalid amount")
            return
        }

        if (state.deadLine == null) {
            state = state.copy(error = "Select deadline")
            return
        }

        viewModelScope.launch {
            repository.insertGoal(
                GoalEntity(
                    name = state.title,
                    targetAmount = amount,
                    currency = state.currency,
                    deadline = state.deadLine!!
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
                        .toEpochMilli()
                )
            )
        }
    }

}