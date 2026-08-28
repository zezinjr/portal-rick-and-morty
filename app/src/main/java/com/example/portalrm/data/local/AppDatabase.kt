package com.example.portalrm.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.portalrm.data.local.dao.CharacterDao
import com.example.portalrm.data.local.dao.EpisodeDao
import com.example.portalrm.data.local.dao.LocationDao
import com.example.portalrm.data.local.dao.UserDao
import com.example.portalrm.data.local.entity.CharacterEntity
import com.example.portalrm.data.local.entity.EpisodeEntity
import com.example.portalrm.data.local.entity.LocationEntity
import com.example.portalrm.data.local.entity.UserEntity

@Database(
    entities = [
        CharacterEntity::class,
        LocationEntity::class,
        EpisodeEntity::class,
        UserEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun characterDao(): CharacterDao
    abstract fun locationDao(): LocationDao
    abstract fun episodeDao(): EpisodeDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "portal_rm_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
