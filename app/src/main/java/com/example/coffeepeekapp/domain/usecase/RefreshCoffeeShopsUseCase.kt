package com.example.coffeepeekapp.domain.usecase

import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import com.example.coffeepeekapp.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * Use case for refreshing coffee shops from remote source
 * Encapsulates business logic for refreshing data
 */
class RefreshCoffeeShopsUseCase @Inject constructor(
    private val repository: CoffeeShopRepository
) {
    /**
     * Executes the use case to refresh coffee shops
     * @param cityId Optional city ID to filter coffee shops
     * @return Flow of Result indicating refresh status
     */
    operator fun invoke(cityId: Int? = null): Flow<Result<Unit>> = flow {
        emit(Result.Loading)
        try {
            // Call explicit refresh method that doesn't trigger getCoffeeShops
            repository.refreshCoffeeShops(cityId)
            emit(Result.Success(Unit))
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }.catch { e ->
        emit(Result.Error(e))
    }
}

