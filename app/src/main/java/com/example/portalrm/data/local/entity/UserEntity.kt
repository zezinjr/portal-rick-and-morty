package com.example.portalrm.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val username: String,
    val password: String,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val lastSyncTime: Long? = null
)
