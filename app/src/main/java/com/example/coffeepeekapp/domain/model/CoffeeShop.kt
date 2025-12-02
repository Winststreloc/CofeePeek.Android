package com.example.coffeepeekapp.domain.model

data class CoffeeShop(
    val id: Int,
    val name: String,
    val description: String,
    val address: Address,
    val photoUrls: List<String>,
    val schedules: List<Schedule>
)



