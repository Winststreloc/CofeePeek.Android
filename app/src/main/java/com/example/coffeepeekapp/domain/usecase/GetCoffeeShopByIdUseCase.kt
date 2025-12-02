package com.example.coffeepeekapp.domain.usecase

import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import com.example.coffeepeekapp.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

/**
 * Use case for getting a single coffee shop by ID
 * Encapsulates business logic for fetching coffee shop details
 */
class GetCoffeeShopByIdUseCase @Inject constructor(
    private val repository: CoffeeShopRepository
) {
    /**
     * Executes the use case
     * @param shopId ID of the coffee shop to fetch
     * @return Flow of Result containing coffee shop or error
     */
    operator fun invoke(shopId: Int): Flow<Result<CoffeeShop>> = flow {
        emit(Result.Loading)
        try {
            // Get all shops and find the one with matching ID
            // In a real app, you'd have a getCoffeeShopById method in the repository
            val shops = repository.getCoffeeShops()
                .catch { e ->
                    if (e is CancellationException) throw e
                    throw e
                }
                .first()
            
            val shop = shops.find { it.id == shopId }
            if (shop != null) {
                emit(Result.Success(shop))
            } else {
                emit(Result.Error(Exception("Coffee shop with ID $shopId not found")))
            }
        } catch (e: CancellationException) {
            // Re-throw cancellation to respect coroutine cancellation
            throw e
        } catch (e: Exception) {
            emit(Result.Error(e))
        }
    }.catch { e ->
        if (e is CancellationException) throw e
        emit(Result.Error(e))
    }
}

