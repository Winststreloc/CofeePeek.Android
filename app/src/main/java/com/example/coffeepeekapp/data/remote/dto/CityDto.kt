package com.example.coffeepeekapp.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Response for GET /api/Internal/cities
 */
data class GetCitiesResponse(
    val cities: List<CityDto>?
)

/**
 * City DTO from API
 */
data class CityDto(
    val id: Int,
    val name: String?
)

