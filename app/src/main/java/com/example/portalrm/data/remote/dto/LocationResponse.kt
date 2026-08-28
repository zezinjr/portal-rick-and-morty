package com.example.portalrm.data.remote.dto

data class LocationResponse(
    val info: InfoResponse,
    val results: List<LocationDto>
)

data class LocationDto(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
    val residents: List<String>,
    val url: String,
    val created: String
)
