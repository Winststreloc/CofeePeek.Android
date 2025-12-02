package com.example.coffeepeekapp.domain.model

data class Address(
    val cityName: String,
    val streetName: String,
    val buildingNumber: String,
    val latitude: Double?,
    val longitude: Double?
) {
    fun fullAddress(): String {
        return listOfNotNull(cityName, streetName, buildingNumber)
            .filter { it.isNotBlank() }
            .joinToString(", ")
    }
}



