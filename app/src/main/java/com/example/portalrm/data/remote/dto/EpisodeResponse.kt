package com.example.portalrm.data.remote.dto

data class EpisodeResponse(
    val info: InfoResponse,
    val results: List<EpisodeDto>
)

data class EpisodeDto(
    val id: Int,
    val name: String,
    val air_date: String,
    val episode: String,
    val characters: List<String>,
    val url: String,
    val created: String
)
