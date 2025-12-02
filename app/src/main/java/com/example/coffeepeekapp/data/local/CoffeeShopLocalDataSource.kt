package com.example.coffeepeekapp.data.local

import com.example.coffeepeekapp.data.local.dao.CoffeeShopDao
import com.example.coffeepeekapp.data.local.mapper.toDomain
import com.example.coffeepeekapp.data.local.mapper.toEntity
import com.example.coffeepeekapp.domain.model.CoffeeShop
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Local data source for coffee shops
 * Handles all Room database operations
 */
class CoffeeShopLocalDataSource @Inject constructor(
    private val dao: CoffeeShopDao
) {
    
    /**
     * Get all coffee shops from local database
     */
    fun getAllCoffeeShops(): Flow<List<CoffeeShop>> {
        return dao.getAllCoffeeShops()
            .map { entities -> entities.map { it.toDomain() } }
    }
    
    /**
     * Get coffee shop by ID from local database
     */
    fun getCoffeeShopById(shopId: Int): Flow<CoffeeShop?> {
        return dao.getCoffeeShopById(shopId)
            .map { entity -> entity?.toDomain() }
    }
    
    /**
     * Get coffee shops by city from local database
     */
    fun getCoffeeShopsByCity(cityName: String): Flow<List<CoffeeShop>> {
        return dao.getCoffeeShopsByCity(cityName)
            .map { entities -> entities.map { it.toDomain() } }
    }
    
    /**
     * Save coffee shops to local database
     */
    suspend fun saveCoffeeShops(coffeeShops: List<CoffeeShop>) {
        val entities = coffeeShops.map { it.toEntity() }
        dao.insertCoffeeShops(entities)
    }
    
    /**
     * Save single coffee shop to local database
     */
    suspend fun saveCoffeeShop(coffeeShop: CoffeeShop) {
        val entity = coffeeShop.toEntity()
        dao.insertCoffeeShop(entity)
    }
    
    /**
     * Clear all coffee shops from local database
     */
    suspend fun clearAllCoffeeShops() {
        dao.deleteAllCoffeeShops()
    }
    
    /**
     * Get last update timestamp
     */
    suspend fun getLastUpdateTime(): Long? {
        return dao.getLastUpdateTime()
    }
}

