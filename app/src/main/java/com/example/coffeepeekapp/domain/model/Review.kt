package com.example.coffeepeekapp.domain.model

data class Review(
    val id: Int,
    val shopId: Int,
    val userId: Int,
    val header: String?,
    val comment: String?,
    val ratingCoffee: Double,
    val ratingService: Double,
    val ratingPlace: Double,
    val createdAt: String
)



