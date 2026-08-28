package com.example.portalrm.repository

import com.example.portalrm.data.local.dao.EpisodeDao
import com.example.portalrm.data.local.entity.EpisodeEntity
import kotlinx.coroutines.flow.Flow

class EpisodeRepository(
    private val dao: EpisodeDao
) {
    fun getEpisodes(): Flow<List<EpisodeEntity>> = dao.getAll()
    suspend fun getEpisodeById(id: Int): EpisodeEntity? = dao.getById(id)
}
