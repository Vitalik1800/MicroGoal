package com.vs18.microgoal.ui.screens.goals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vs18.microgoal.data.local.entity.GoalEntity
import com.vs18.microgoal.data.repository.GoalRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GoalsListViewModel(
    private val repository: GoalRepository
) : ViewModel() {

    val currency: String = "USD"

    val goals: StateFlow<List<GoalEntity>> =
        repository
            .getAllGoals()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    fun createGoal(
        title: String,
        amount: Double,
        deadline: Long
    ): Result<Unit> {

        val validationError = validateGoal(title, amount)

        if (validationError != null) {
            return Result.failure(Exception(validationError))
        }

        val goal = GoalEntity(
            name = title.trim(),
            targetAmount = amount,
            currency = currency,
            deadline = deadline
        )

        viewModelScope.launch {
            repository.insertGoal(goal)
        }

        return Result.success(Unit)
    }

    fun updateGoal(goal: GoalEntity) {

        val validationError = validateGoal(
            goal.name,
            goal.targetAmount
        )

        if (validationError != null) return

        viewModelScope.launch {
            repository.updateGoal(goal)
        }
    }

    fun deleteGoal(goal: GoalEntity) {
        viewModelScope.launch {
            repository.deleteGoal(goal)
        }
    }

    private fun validateGoal(
        title: String,
        amount: Double
    ): String? {

        if (title.isBlank()) {
            return "Goal title cannot be empty"
        }

        if (title.length < 3) {
            return "Title must be at least 3 characters"
        }

        if (amount <= 0) {
            return "Amount must be greater than 0"
        }

        if (amount > 1_000_000_000) {
            return "Amount is unrealistically large"
        }

        return null
    }
}