package com.example.coffeepeekapp.domain.usecase

import androidx.paging.PagingData
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for getting paginated list of coffee shops
 * Encapsulates business logic for fetching coffee shops with pagination
 */
class GetCoffeeShopsPagedUseCase @Inject constructor(
    private val repository: CoffeeShopRepository
) {
    /**
     * Executes the use case
     * @param cityId Optional city ID to filter coffee shops
     * @return Flow of PagingData containing coffee shops
     */
    operator fun invoke(cityId: Int? = null): Flow<PagingData<CoffeeShop>> {
        return repository.getCoffeeShopsPaged(cityId)
    }
}

