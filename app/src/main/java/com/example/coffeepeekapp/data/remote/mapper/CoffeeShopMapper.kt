package com.example.coffeepeekapp.data.remote.mapper

import com.example.coffeepeekapp.data.remote.dto.AddressDto
import com.example.coffeepeekapp.data.remote.dto.CoffeeShopDto
import com.example.coffeepeekapp.data.remote.dto.ScheduleDto
import com.example.coffeepeekapp.data.remote.dto.ShopPhotoDto
import com.example.coffeepeekapp.domain.model.Address
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.model.Schedule

/**
 * Mapper to convert DTOs to Domain models
 */
object CoffeeShopMapper {
    
    fun CoffeeShopDto.toDomain(): CoffeeShop {
        return CoffeeShop(
            id = this.id,
            name = this.name ?: "",
            description = this.description ?: "",
            address = this.address?.toDomain() ?: Address("", "", "", null, null),
            photoUrls = this.shopPhotos?.mapNotNull { it.url } ?: emptyList(),
            schedules = this.schedules?.map { it.toDomain() } ?: emptyList()
        )
    }
    
    fun AddressDto.toDomain(): Address {
        return Address(
            cityName = this.cityName ?: "",
            streetName = this.streetName ?: "",
            buildingNumber = this.buildingNumber ?: "",
            latitude = this.latitude,
            longitude = this.longitude
        )
    }
    
    fun ScheduleDto.toDomain(): Schedule {
        return Schedule(
            dayOfWeek = this.dayOfWeek,
            openingTime = this.openingTime,
            closingTime = this.closingTime,
            isOpen24Hours = this.isOpen24Hours
        )
    }
}



