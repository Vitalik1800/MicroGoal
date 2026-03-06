package com.vs18.microgoal.ui.screens.stages

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vs18.microgoal.data.repository.StageRepository

class StagesViewModelFactory(
    private val repository: StageRepository,
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(StagesViewModel::class.java)) {

            @Suppress("UNCHECKED_CAST")
            return StagesViewModel(
                repository = repository,
                context = context
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}