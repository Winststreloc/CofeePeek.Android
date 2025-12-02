package com.example.coffeepeekapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.coffeepeekapp.data.local.converter.ScheduleListConverter
import com.example.coffeepeekapp.data.local.converter.StringListConverter
import com.example.coffeepeekapp.data.local.dao.CoffeeShopDao
import com.example.coffeepeekapp.data.local.entity.CoffeeShopEntity

/**
 * Room Database for CoffeePeek App
 * Manages local data storage
 */
@Database(
    entities = [CoffeeShopEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(
    ScheduleListConverter::class,
    StringListConverter::class
)
abstract class CoffeePeekDatabase : RoomDatabase() {
    
    abstract fun coffeeShopDao(): CoffeeShopDao
    
    companion object {
        const val DATABASE_NAME = "coffeepeek_database"
    }
}

