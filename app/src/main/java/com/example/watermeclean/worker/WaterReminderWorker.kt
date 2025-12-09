package com.example.watermeclean.worker

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.watermeclean.R

class WaterReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        // Read the plant name that was passed in from WorkManager
        val plantName = inputData.getString(NAME_KEY) ?: return Result.failure()

        showNotification(plantName)
        return Result.success()
    }

    @SuppressLint("MissingPermission")
    private fun showNotification(plantName: String) {
        val channelId = CHANNEL_ID

        // Create notification channel on Android 8.0+ (required)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                applicationContext.getString(R.string.notification_channel_name),
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = applicationContext.getString(
                    R.string.notification_channel_description
                )
            }

            val manager = applicationContext.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager
            manager.createNotificationChannel(channel)
        }

        // Build the notification
        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(R.mipmap.ic_launcher) // default launcher icon
            .setContentTitle(
                applicationContext.getString(R.string.notification_title)
            )
            .setContentText(
                applicationContext.getString(R.string.notification_body) + " " + plantName
            )
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        // Show it
        NotificationManagerCompat.from(applicationContext)
            .notify(plantName.hashCode(), notification)
    }

    companion object {
        const val NAME_KEY = "plant_name"
        private const val CHANNEL_ID = "water_reminders"
    }
}
