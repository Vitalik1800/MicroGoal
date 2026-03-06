package com.vs18.microgoal.ui.screens.goals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vs18.microgoal.data.repository.GoalRepository

class GoalsListViewModelFactory(
    private val repository: GoalRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return GoalsListViewModel(repository) as T
    }
}