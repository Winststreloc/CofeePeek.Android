package com.example.coffeepeekapp.domain.repository

import com.example.coffeepeekapp.domain.model.CoffeeShop
import kotlinx.coroutines.flow.Flow

interface CoffeeShopRepository {
    fun getCoffeeShops(cityId: Int? = null): Flow<List<CoffeeShop>>
}
