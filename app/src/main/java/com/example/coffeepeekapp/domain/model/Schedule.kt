package com.example.coffeepeekapp.domain.model

data class Schedule(
    val dayOfWeek: Int,
    val openingTime: String?,
    val closingTime: String?,
    val isOpen24Hours: Boolean
)



