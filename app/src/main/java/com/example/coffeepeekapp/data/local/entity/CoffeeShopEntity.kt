package com.example.coffeepeekapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.coffeepeekapp.data.local.converter.ScheduleListConverter
import com.example.coffeepeekapp.data.local.converter.StringListConverter

/**
 * Room Entity for CoffeeShop
 * Represents coffee shop data stored locally in the database
 */
@Entity(tableName = "coffee_shops")
@TypeConverters(
    ScheduleListConverter::class,
    StringListConverter::class
)
data class CoffeeShopEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String,
    val cityName: String,
    val streetName: String,
    val buildingNumber: String,
    val latitude: Double?,
    val longitude: Double?,
    val photoUrls: List<String>,
    val schedules: List<ScheduleEntity>,
    val lastUpdated: Long = System.currentTimeMillis()
)

/**
 * Room Entity for Schedule
 * Embedded in CoffeeShopEntity via TypeConverter
 */
data class ScheduleEntity(
    val dayOfWeek: Int,
    val openingTime: String?,
    val closingTime: String?,
    val isOpen24Hours: Boolean
)

