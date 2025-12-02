package com.example.coffeepeekapp.data.remote.api

import com.example.coffeepeekapp.data.remote.dto.ApiResponse
import com.example.coffeepeekapp.data.remote.dto.GetCoffeeShopsResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

/**
 * Retrofit API interface for CoffeePeek API
 */
interface CoffeePeekApi {
    
    /**
     * Get list of coffee shops
     * @param cityId Optional city ID filter
     * @param pageNumber Page number (default: 1)
     * @param pageSize Page size (default: 10)
     */
    @GET("api/CoffeeShop")
    suspend fun getCoffeeShops(
        @Query("cityId") cityId: Int? = null,
        @Query("pageNumber") pageNumber: Int = 1,
        @Query("pageSize") pageSize: Int = 10
    ): ApiResponse<GetCoffeeShopsResponse>
    
    /**
     * Get list of cities
     */
    @GET("api/Internal/cities")
    suspend fun getCities(): ApiResponse<com.example.coffeepeekapp.data.remote.dto.GetCitiesResponse>
}



