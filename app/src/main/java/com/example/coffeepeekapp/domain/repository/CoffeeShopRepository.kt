package com.example.coffeepeekapp.domain.repository

import androidx.paging.PagingData
import com.example.coffeepeekapp.domain.model.CoffeeShop
import kotlinx.coroutines.flow.Flow

interface CoffeeShopRepository {
    /**
     * Get coffee shops with pagination support
     * @param cityId Optional city ID to filter coffee shops
     * @return Flow of PagingData for reactive pagination
     */
    fun getCoffeeShopsPaged(cityId: Int? = null): Flow<PagingData<CoffeeShop>>
    
    /**
     * Get coffee shops as simple Flow (for backward compatibility)
     * @deprecated Use getCoffeeShopsPaged instead
     */
    @Deprecated("Use getCoffeeShopsPaged for better performance")
    fun getCoffeeShops(cityId: Int? = null): Flow<List<CoffeeShop>>
    
    /**
     * Refresh coffee shops from remote API and save to local database
     * This method should be called explicitly for refresh operations
     */
    suspend fun refreshCoffeeShops(cityId: Int? = null)
}
