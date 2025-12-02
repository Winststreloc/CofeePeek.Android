package com.example.coffeepeekapp.data.local.converter

import androidx.room.TypeConverter
import com.example.coffeepeekapp.data.local.entity.ScheduleEntity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

// Address is stored as separate fields in CoffeeShopEntity, no converter needed

/**
 * Type converter for List<String> (photo URLs)
 */
class StringListConverter {
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return Gson().toJson(value)
    }
    
    @TypeConverter
    fun toStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return Gson().fromJson(value, listType) ?: emptyList()
    }
}

/**
 * Type converter for List<ScheduleEntity>
 */
class ScheduleListConverter {
    @TypeConverter
    fun fromScheduleList(value: List<ScheduleEntity>): String {
        return Gson().toJson(value)
    }
    
    @TypeConverter
    fun toScheduleList(value: String): List<ScheduleEntity> {
        val listType = object : TypeToken<List<ScheduleEntity>>() {}.type
        return Gson().fromJson(value, listType) ?: emptyList()
    }
}

