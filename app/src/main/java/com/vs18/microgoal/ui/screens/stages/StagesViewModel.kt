package com.vs18.microgoal.ui.screens.stages

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vs18.microgoal.data.local.entity.StageEntity
import com.vs18.microgoal.data.repository.StageRepository
import com.vs18.microgoal.notifications.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StagesViewModel(
    private val repository: StageRepository,
    private val context: Context
) : ViewModel() {

    private val _stages = MutableStateFlow<List<StageEntity>>(emptyList())
    val stages: StateFlow<List<StageEntity>> = _stages

    fun observeStages(goalId: Long) {
        viewModelScope.launch {
            repository.getStagesForGoal(goalId).collect { stages ->
                _stages.value = stages
            }
        }
    }

    fun createStage(stage: StageEntity) {
        viewModelScope.launch {

            repository.insertStage(stage)

            ReminderScheduler.scheduleReminder(
                context = context,
                stage = stage
            )
        }
    }

    fun updateStage(stage: StageEntity) {
        viewModelScope.launch {
            repository.updateStage(stage)
        }
    }

    fun deleteStage(stage: StageEntity) {
        viewModelScope.launch {
            repository.deleteStage(stage)
        }
    }
}