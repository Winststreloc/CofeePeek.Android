package com.example.coffeepeekapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.coffeepeekapp.data.local.CoffeeShopLocalDataSource
import com.example.coffeepeekapp.data.remote.api.CoffeePeekApi
import com.example.coffeepeekapp.data.remote.dto.ApiResponse
import com.example.coffeepeekapp.data.remote.dto.GetCoffeeShopsResponse
import com.example.coffeepeekapp.data.remote.mapper.CoffeeShopMapper.toDomain
import com.example.coffeepeekapp.data.remote.paging.CoffeeShopPagingSource
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Repository implementation with offline-first approach
 * Combines Remote (API) and Local (Room) data sources
 * Supports pagination via Paging 3
 */
class CoffeeShopRepositoryImpl @Inject constructor(
    private val api: CoffeePeekApi,
    private val localDataSource: CoffeeShopLocalDataSource
) : CoffeeShopRepository {
    
    override fun getCoffeeShopsPaged(cityId: Int?): Flow<PagingData<CoffeeShop>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                enablePlaceholders = false,
                initialLoadSize = 10
            ),
            pagingSourceFactory = {
                CoffeeShopPagingSource(api, cityId)
            }
        ).flow
    }
    
    @Deprecated("Use getCoffeeShopsPaged instead")
    override fun getCoffeeShops(cityId: Int?): Flow<List<CoffeeShop>> {
        // Offline-first approach: return local data
        // Refresh from remote only on first load if local data is empty
        return localDataSource.getAllCoffeeShops()
            .onStart {
                // Check if we have data, if not, load from remote
                val lastUpdate = localDataSource.getLastUpdateTime()
                if (lastUpdate == null) {
                    // First time loading - fetch from remote
                    try {
                        refreshCoffeeShops(cityId)
                    } catch (e: Exception) {
                        // Silently fail - will show empty state
                        if (e is CancellationException) throw e
                    }
                }
            }
    }
    
    override suspend fun refreshCoffeeShops(cityId: Int?) {
        try {
            val response = api.getCoffeeShops(cityId = cityId, pageNumber = 1, pageSize = 100)
            
            if (response.success && response.data != null) {
                val coffeeShops = response.data.content?.map { it.toDomain() } ?: emptyList()
                // Save to local database
                localDataSource.saveCoffeeShops(coffeeShops)
            } else {
                throw IOException(response.message ?: "Failed to refresh coffee shops")
            }
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            throw IOException("Network error: ${e.message}", e)
        }
    }
}

