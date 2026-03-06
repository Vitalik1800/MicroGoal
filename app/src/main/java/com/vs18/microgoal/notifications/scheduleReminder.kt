package com.vs18.microgoal.notifications

import android.content.Context
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.vs18.microgoal.data.local.entity.StageEntity
import java.util.concurrent.TimeUnit

object ReminderScheduler {

    fun scheduleReminder(
        context: Context,
        stage: StageEntity
    ) {

        val delay =
            stage.deadline - System.currentTimeMillis() - (24 * 60 * 60 * 1000)

        if (delay <= 0) return

        val request =
            OneTimeWorkRequestBuilder<StageReminderWorker>()
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .setInputData(
                    workDataOf(
                        "title" to stage.name
                    )
                )
                .build()

        WorkManager
            .getInstance(context)
            .enqueue(request)
    }
}