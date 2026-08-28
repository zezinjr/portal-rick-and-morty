package com.example.portalrm.repository

import com.example.portalrm.data.local.dao.UserDao
import com.example.portalrm.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

class UserRepository(
    private val dao: UserDao
) {
    fun getUserFlow(): Flow<UserEntity?> = dao.getUserFlow()

    suspend fun getUserByUsername(username: String): UserEntity? = dao.getUserByUsername(username)

    suspend fun insertUser(user: UserEntity) = dao.insert(user)

    suspend fun updateLocation(username: String, lat: Double, long: Double) =
        dao.updateLocation(username, lat, long)
}
