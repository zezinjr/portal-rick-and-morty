package com.example.portalrm.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.portalrm.data.SyncManager
import com.example.portalrm.data.local.AppDatabase
import com.example.portalrm.data.remote.RetrofitInstance

class SyncWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val database = AppDatabase.getDatabase(applicationContext)
        val syncManager = SyncManager(
            api = RetrofitInstance.api,
            characterDao = database.characterDao(),
            locationDao = database.locationDao(),
            episodeDao = database.episodeDao(),
            userDao = database.userDao()
        )

        return try {
            syncManager.syncAll()
            showNotification("Sincronização Concluída", "Os dados do portal foram atualizados.")
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

    private fun showNotification(title: String, message: String) {
        val notificationManager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channelId = "sync_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Sync Notifications", NotificationManager.IMPORTANCE_DEFAULT)
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.stat_notify_sync)
            .build()

        notificationManager.notify(1, notification)
    }
}
