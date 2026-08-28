package com.example.portalrm

import android.app.Application
import androidx.work.*
import com.example.portalrm.data.local.AppDatabase
import com.example.portalrm.repository.*
import com.example.portalrm.worker.SyncWorker
import java.util.concurrent.TimeUnit

class PortalApp : Application() {

    lateinit var characterRepository: CharacterRepository
    lateinit var locationRepository: LocationRepository
    lateinit var episodeRepository: EpisodeRepository
    lateinit var userRepository: UserRepository

    override fun onCreate() {
        super.onCreate()
        val database = AppDatabase.getDatabase(this)
        characterRepository = CharacterRepository(database.characterDao())
        locationRepository = LocationRepository(database.locationDao())
        episodeRepository = EpisodeRepository(database.episodeDao())
        userRepository = UserRepository(database.userDao())

        setupPeriodicSync()
    }

    private fun setupPeriodicSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val syncRequest = PeriodicWorkRequestBuilder<SyncWorker>(15, TimeUnit.MINUTES)
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "SyncWork",
            ExistingPeriodicWorkPolicy.KEEP,
            syncRequest
        )
    }
}
