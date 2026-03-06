package com.vs18.microgoal.notifications

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class StageReminderWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {

        val title = inputData.getString("title") ?: return Result.success()

        NotificationHelper.showNotification(
            applicationContext,
            "Stage deadline soon",
            "Stage \"$title\" deadline is tomorrow"
        )

        return Result.success()
    }
}