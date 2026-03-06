package com.vs18.microgoal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "goals")
data class GoalEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,
    val targetAmount: Double,
    val currency: String,
    val deadline: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)