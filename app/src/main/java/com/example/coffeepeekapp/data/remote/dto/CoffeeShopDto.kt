package com.example.coffeepeekapp.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Response wrapper from API
 */
data class ApiResponse<T>(
    val success: Boolean,
    val message: String?,
    val data: T?
)

/**
 * Response for GET /api/CoffeeShop
 */
data class GetCoffeeShopsResponse(
    val content: List<CoffeeShopDto>?
)

/**
 * CoffeeShop DTO from API
 */
data class CoffeeShopDto(
    val id: Int,
    val name: String?,
    val description: String?,
    val address: AddressDto?,
    @SerializedName("shopContact")
    val shopContact: ShopContactDto?,
    @SerializedName("shopPhotos")
    val shopPhotos: List<ShopPhotoDto>?,
    val schedules: List<ScheduleDto>?
)

/**
 * Address DTO from API
 */
data class AddressDto(
    @SerializedName("cityName")
    val cityName: String?,
    @SerializedName("streetName")
    val streetName: String?,
    @SerializedName("buildingNumber")
    val buildingNumber: String?,
    @SerializedName("postalCode")
    val postalCode: String?,
    val latitude: Double?,
    val longitude: Double?
)

/**
 * Shop Contact DTO from API
 */
data class ShopContactDto(
    @SerializedName("phoneNumber")
    val phoneNumber: String?,
    @SerializedName("instagramLink")
    val instagramLink: String?
)

/**
 * Shop Photo DTO from API
 */
data class ShopPhotoDto(
    val url: String?
)

/**
 * Schedule DTO from API
 */
data class ScheduleDto(
    @SerializedName("dayOfWeek")
    val dayOfWeek: Int,
    @SerializedName("openingTime")
    val openingTime: String?,
    @SerializedName("closingTime")
    val closingTime: String?,
    @SerializedName("isOpen24Hours")
    val isOpen24Hours: Boolean
)



