package com.example.coffeepeekapp.data.remote

import com.example.coffeepeekapp.data.remote.api.CoffeePeekApi
import com.example.coffeepeekapp.data.remote.dto.ApiResponse
import com.example.coffeepeekapp.data.remote.dto.GetCoffeeShopsResponse
import com.example.coffeepeekapp.data.remote.mapper.CoffeeShopMapper.toDomain
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Repository implementation using Retrofit API
 */
class CoffeeShopRepositoryImpl @Inject constructor(
    private val api: CoffeePeekApi
) : CoffeeShopRepository {
    
    override fun getCoffeeShops(cityId: Int?): Flow<List<CoffeeShop>> = flow {
        try {
            val response = api.getCoffeeShops(cityId = cityId)
            
            if (response.success && response.data != null) {
                val coffeeShops = response.data.content?.map { it.toDomain() } ?: emptyList()
                emit(coffeeShops)
            } else {
                throw IOException(response.message ?: "Failed to fetch coffee shops")
            }
        } catch (e: CancellationException) {
            // Re-throw cancellation to respect coroutine cancellation
            throw e
        }
    }.catch { e ->
        when (e) {
            is CancellationException -> throw e
            is HttpException -> throw IOException("HTTP error: ${e.code()} - ${e.message()}", e)
            is IOException -> throw IOException("Network error: ${e.message}", e)
            else -> throw IOException("Unexpected error: ${e.message}", e)
        }
    }
}

