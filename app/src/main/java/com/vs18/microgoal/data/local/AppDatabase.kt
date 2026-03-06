package com.vs18.microgoal.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.vs18.microgoal.data.local.dao.GoalDao
import com.vs18.microgoal.data.local.dao.StageDao
import com.vs18.microgoal.data.local.entity.GoalEntity
import com.vs18.microgoal.data.local.entity.StageEntity

@Database(
    entities = [GoalEntity::class, StageEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun goalDao(): GoalDao
    abstract fun stageDao(): StageDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "microgoal_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }

}