package com.vs18.microgoal.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.vs18.microgoal.data.local.entity.StageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(stage: StageEntity)

    @Update
    suspend fun update(stage: StageEntity)

    @Delete
    suspend fun delete(stage: StageEntity)

    @Query("SELECT * FROM stages WHERE goalId = :goalId")
    fun getStagesForGoal(goalId: Long): Flow<List<StageEntity>>

    @Query("SELECT * FROM stages")
    fun getAllStages(): Flow<List<StageEntity>>
}