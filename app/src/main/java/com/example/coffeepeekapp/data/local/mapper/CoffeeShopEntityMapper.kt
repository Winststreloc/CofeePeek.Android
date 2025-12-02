package com.example.coffeepeekapp.data.local.mapper

import com.example.coffeepeekapp.data.local.entity.CoffeeShopEntity
import com.example.coffeepeekapp.data.local.entity.ScheduleEntity
import com.example.coffeepeekapp.domain.model.Address
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.model.Schedule

/**
 * Mapper functions to convert between Entity and Domain models
 */

/**
 * Convert Entity to Domain model
 */
fun CoffeeShopEntity.toDomain(): CoffeeShop {
    return CoffeeShop(
        id = this.id,
        name = this.name,
        description = this.description,
        address = Address(
            cityName = this.cityName,
            streetName = this.streetName,
            buildingNumber = this.buildingNumber,
            latitude = this.latitude,
            longitude = this.longitude
        ),
        photoUrls = this.photoUrls,
        schedules = this.schedules.map { it.toDomain() }
    )
}

/**
 * Convert Domain model to Entity
 */
fun CoffeeShop.toEntity(): CoffeeShopEntity {
    return CoffeeShopEntity(
        id = this.id,
        name = this.name,
        description = this.description,
        cityName = this.address.cityName,
        streetName = this.address.streetName,
        buildingNumber = this.address.buildingNumber,
        latitude = this.address.latitude,
        longitude = this.address.longitude,
        photoUrls = this.photoUrls,
        schedules = this.schedules.map { it.toEntity() }
    )
}

/**
 * Convert Schedule Entity to Domain
 */
fun ScheduleEntity.toDomain(): Schedule {
    return Schedule(
        dayOfWeek = this.dayOfWeek,
        openingTime = this.openingTime,
        closingTime = this.closingTime,
        isOpen24Hours = this.isOpen24Hours
    )
}

/**
 * Convert Schedule Domain to Entity
 */
fun Schedule.toEntity(): ScheduleEntity {
    return ScheduleEntity(
        dayOfWeek = this.dayOfWeek,
        openingTime = this.openingTime,
        closingTime = this.closingTime,
        isOpen24Hours = this.isOpen24Hours
    )
}

