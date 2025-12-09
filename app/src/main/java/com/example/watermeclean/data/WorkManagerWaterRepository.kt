package com.example.watermeclean.data


import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.watermeclean.worker.WaterReminderWorker
import java.util.concurrent.TimeUnit

class WorkManagerWaterRepository(context: Context) {

    private val workManager = WorkManager.getInstance(context)

    fun scheduleReminder(plantName: String, delaySeconds: Long) {
        val data = workDataOf(
            WaterReminderWorker.NAME_KEY to plantName
        )

        val request = OneTimeWorkRequestBuilder<WaterReminderWorker>()
            .setInitialDelay(delaySeconds, TimeUnit.SECONDS)
            .setInputData(data)
            .build()

        val uniqueWorkName = "water_reminder_$plantName"

        workManager.enqueueUniqueWork(
            uniqueWorkName,
            ExistingWorkPolicy.REPLACE,
            request
        )
    }
}
