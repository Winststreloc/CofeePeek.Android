package com.example.coffeepeekapp.domain.usecase

import com.example.coffeepeekapp.data.remote.api.CoffeePeekApi
import com.example.coffeepeekapp.data.remote.dto.ApiResponse
import com.example.coffeepeekapp.data.remote.dto.CityDto
import com.example.coffeepeekapp.data.remote.dto.GetCitiesResponse
import com.example.coffeepeekapp.domain.model.City
import com.example.coffeepeekapp.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Use case for getting list of cities
 */
class GetCitiesUseCase @Inject constructor(
    private val api: CoffeePeekApi
) {
    operator fun invoke(): Flow<Result<List<City>>> = flow {
        emit(Result.Loading)
        try {
            val response = api.getCities()
            if (response.success && response.data != null) {
                val cities = response.data.cities?.map { it.toDomain() } ?: emptyList()
                emit(Result.Success(cities))
            } else {
                emit(Result.Error(Exception(response.message ?: "Failed to load cities")))
            }
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }.catch { e ->
        emit(Result.Error(e))
    }
}

/**
 * Extension function to convert CityDto to Domain model
 */
private fun CityDto.toDomain(): City {
    return City(
        id = this.id,
        name = this.name ?: ""
    )
}

