package com.example.portalrm.data.remote

import com.example.portalrm.data.remote.dto.CharacterDto
import com.example.portalrm.data.remote.dto.CharacterResponse
import com.example.portalrm.data.remote.dto.EpisodeDto
import com.example.portalrm.data.remote.dto.EpisodeResponse
import com.example.portalrm.data.remote.dto.LocationDto
import com.example.portalrm.data.remote.dto.LocationResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickyMortyApi {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int = 1
    ): CharacterResponse

    @GET("character/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ): CharacterDto

    @GET("location")
    suspend fun getLocations(
        @Query("page") page: Int = 1
    ): LocationResponse

    @GET("location/{id}")
    suspend fun getLocation(
        @Path("id") id: Int
    ): LocationDto

    @GET("episode")
    suspend fun getEpisodes(
        @Query("page") page: Int = 1
    ): EpisodeResponse

    @GET("episode/{id}")
    suspend fun getEpisode(
        @Path("id") id: Int
    ): EpisodeDto
}