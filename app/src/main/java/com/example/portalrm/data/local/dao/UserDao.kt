package com.example.portalrm.data.local.dao

import androidx.room.*
import com.example.portalrm.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: UserEntity)

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getUserByUsername(username: String): UserEntity?

    @Query("UPDATE users SET latitude = :lat, longitude = :long WHERE username = :username")
    suspend fun updateLocation(username: String, lat: Double, long: Double)

    @Query("UPDATE users SET lastSyncTime = :time WHERE username = :username")
    suspend fun updateLastSyncTime(username: String, time: Long)

    @Query("SELECT * FROM users LIMIT 1")
    fun getUserFlow(): Flow<UserEntity?>
}
