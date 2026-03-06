package com.vs18.microgoal.analytics

import com.vs18.microgoal.data.local.entity.StageEntity

object ProgressCalculator {

    fun calculateGoalProgress(stages: List<StageEntity>): Float {

        val total = stages.sumOf { it.amount }

        val completed = stages
            .filter { it.completed }
            .sumOf { it.amount }

        if (total == 0.0) return 0f

        return (completed / total).toFloat()
    }

}