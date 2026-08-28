package com.example.portalrm.service

import android.app.*
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.portalrm.data.SyncManager
import com.example.portalrm.data.local.AppDatabase
import com.example.portalrm.data.remote.RetrofitInstance
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SyncForegroundService : Service() {

    private val serviceScope = CoroutineScope(Dispatchers.IO)
    private val channelId = "foreground_sync_channel"

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        createNotificationChannel()
        val notification = createNotification("Sincronizando...", "Buscando dados da API Rick and Morty")
        startForeground(2, notification)

        syncData()

        return START_NOT_STICKY
    }

    private fun syncData() {
        serviceScope.launch {
            val database = AppDatabase.getDatabase(applicationContext)
            val syncManager = SyncManager(
                api = RetrofitInstance.api,
                characterDao = database.characterDao(),
                locationDao = database.locationDao(),
                episodeDao = database.episodeDao(),
                userDao = database.userDao()
            )

            try {
                syncManager.syncAll()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                stopSelf()
            }
        }
    }

    private fun createNotification(title: String, message: String): Notification {
        return NotificationCompat.Builder(this, channelId)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.stat_notify_sync)
            .setOngoing(true)
            .build()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Foreground Sync",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
