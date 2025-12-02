package com.example.coffeepeekapp.domain.usecase

import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import com.example.coffeepeekapp.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Use case for getting list of coffee shops
 * Encapsulates business logic for fetching coffee shops
 */
class GetCoffeeShopsUseCase @Inject constructor(
    private val repository: CoffeeShopRepository
) {
    /**
     * Executes the use case
     * @param cityId Optional city ID to filter coffee shops
     * @return Flow of Result containing list of coffee shops
     */
    operator fun invoke(cityId: Int? = null): Flow<Result<List<CoffeeShop>>> = flow {
        emit(Result.Loading)
        try {
            repository.getCoffeeShops(cityId).collect { shops ->
                emit(Result.Success(shops))
            }
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }.catch { e ->
        emit(Result.Error(e))
    }
}

