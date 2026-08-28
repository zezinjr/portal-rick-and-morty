package com.example.portalrm.data.remote.dto

data class CharacterResponse(
    val info: InfoResponse,
    val results: List<CharacterDto>
)

data class InfoResponse(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val image: String,
    val gender: String,
    val origin: OriginDto,
    val location: LocationReferenceDto,
    val episode: List<String>
)

data class OriginDto(
    val name: String,
    val url: String
)

data class LocationReferenceDto(
    val name: String,
    val url: String
)