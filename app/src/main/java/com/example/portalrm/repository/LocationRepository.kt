package com.example.portalrm.repository

import com.example.portalrm.data.local.dao.LocationDao
import com.example.portalrm.data.local.entity.LocationEntity
import kotlinx.coroutines.flow.Flow

class LocationRepository(
    private val dao: LocationDao
) {
    fun getLocations(): Flow<List<LocationEntity>> = dao.getAll()
    suspend fun getLocationById(id: Int): LocationEntity? = dao.getById(id)
}
