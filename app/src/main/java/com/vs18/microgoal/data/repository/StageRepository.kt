package com.vs18.microgoal.data.repository

import com.vs18.microgoal.data.local.dao.StageDao
import com.vs18.microgoal.data.local.entity.StageEntity

class StageRepository(
    private val stageDao: StageDao
) {

    fun getStagesForGoal(goalId: Long) =
        stageDao.getStagesForGoal(goalId)

    fun getAllStages() =
        stageDao.getAllStages()

    suspend fun insertStage(stage: StageEntity) =
        stageDao.insert(stage)

    suspend fun updateStage(stage: StageEntity) =
        stageDao.update(stage)

    suspend fun deleteStage(stage: StageEntity) =
        stageDao.delete(stage)
}