package com.vs18.microgoal.data.repository

import com.vs18.microgoal.data.local.dao.GoalDao
import com.vs18.microgoal.data.local.dao.StageDao
import com.vs18.microgoal.data.local.entity.GoalEntity
import com.vs18.microgoal.data.local.entity.StageEntity

class GoalRepository(
    private val goalDao: GoalDao
) {

    fun getAllGoals() = goalDao.getAllGoals()

    fun getGoalById(id: Long) =
        goalDao.getGoalById(id)

    suspend fun insertGoal(goal: GoalEntity) =
        goalDao.insert(goal)

    suspend fun updateGoal(goal: GoalEntity) =
        goalDao.update(goal)

    suspend fun deleteGoal(goal: GoalEntity) =
        goalDao.delete(goal)
}