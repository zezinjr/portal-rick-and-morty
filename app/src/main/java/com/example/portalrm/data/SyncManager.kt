package com.example.portalrm.data

import com.example.portalrm.data.local.dao.CharacterDao
import com.example.portalrm.data.local.dao.EpisodeDao
import com.example.portalrm.data.local.dao.LocationDao
import com.example.portalrm.data.local.dao.UserDao
import com.example.portalrm.data.local.entity.CharacterEntity
import com.example.portalrm.data.local.entity.EpisodeEntity
import com.example.portalrm.data.local.entity.LocationEntity
import com.example.portalrm.data.remote.RickyMortyApi

class SyncManager(
    private val api: RickyMortyApi,
    private val characterDao: CharacterDao,
    private val locationDao: LocationDao,
    private val episodeDao: EpisodeDao,
    private val userDao: UserDao
) {

    suspend fun syncAll() {
        syncCharacters()
        syncLocations()
        syncEpisodes()
        userDao.updateLastSyncTime("admin", System.currentTimeMillis())
    }

    suspend fun syncCharacters() {
        val response = api.getCharacters()
        val entities = response.results.map {
            CharacterEntity(
                id = it.id,
                name = it.name,
                status = it.status,
                species = it.species,
                imageUrl = it.image,
                gender = it.gender,
                origin = it.origin.name,
                episodeCount = it.episode.size
            )
        }
        characterDao.insertAll(entities)
    }

    suspend fun syncLocations() {
        val response = api.getLocations()
        val entities = response.results.map {
            LocationEntity(
                id = it.id,
                name = it.name,
                type = it.type,
                dimension = it.dimension,
                residentsCount = it.residents.size
            )
        }
        locationDao.insertAll(entities)
    }

    suspend fun syncEpisodes() {
        val response = api.getEpisodes()
        val entities = response.results.map {
            EpisodeEntity(
                id = it.id,
                name = it.name,
                airDate = it.air_date,
                episodeCode = it.episode,
                charactersCount = it.characters.size
            )
        }
        episodeDao.insertAll(entities)
    }
}
