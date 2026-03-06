package com.vs18.microgoal.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "stages",
    foreignKeys = [
        ForeignKey(
            entity = GoalEntity::class,
            parentColumns = ["id"],
            childColumns = ["goalId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("goalId")]
)
data class StageEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val goalId: Long,
    val name: String,
    val amount: Double,
    val deadline: Long,
    val description: String?,
    val completed: Boolean = false
)