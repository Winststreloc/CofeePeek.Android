package com.example.coffeepeekapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.coffeepeekapp.data.local.entity.CoffeeShopEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for CoffeeShop operations
 */
@Dao
interface CoffeeShopDao {
    
    /**
     * Get all coffee shops as Flow
     */
    @Query("SELECT * FROM coffee_shops ORDER BY name ASC")
    fun getAllCoffeeShops(): Flow<List<CoffeeShopEntity>>
    
    /**
     * Get coffee shop by ID
     */
    @Query("SELECT * FROM coffee_shops WHERE id = :shopId")
    fun getCoffeeShopById(shopId: Int): Flow<CoffeeShopEntity?>
    
    /**
     * Get coffee shops by city name
     */
    @Query("SELECT * FROM coffee_shops WHERE cityName = :cityName ORDER BY name ASC")
    fun getCoffeeShopsByCity(cityName: String): Flow<List<CoffeeShopEntity>>
    
    /**
     * Insert or update coffee shops
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCoffeeShops(coffeeShops: List<CoffeeShopEntity>)
    
    /**
     * Insert or update single coffee shop
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCoffeeShop(coffeeShop: CoffeeShopEntity)
    
    /**
     * Delete all coffee shops
     */
    @Query("DELETE FROM coffee_shops")
    suspend fun deleteAllCoffeeShops()
    
    /**
     * Delete coffee shop by ID
     */
    @Query("DELETE FROM coffee_shops WHERE id = :shopId")
    suspend fun deleteCoffeeShop(shopId: Int)
    
    /**
     * Get last update timestamp
     */
    @Query("SELECT MAX(lastUpdated) FROM coffee_shops")
    suspend fun getLastUpdateTime(): Long?
}

