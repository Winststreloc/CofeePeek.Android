package com.example.coffeepeekapp.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.coffeepeekapp.data.remote.api.CoffeePeekApi
import com.example.coffeepeekapp.data.remote.dto.ApiResponse
import com.example.coffeepeekapp.data.remote.dto.GetCoffeeShopsResponse
import com.example.coffeepeekapp.data.remote.mapper.CoffeeShopMapper.toDomain
import com.example.coffeepeekapp.domain.model.CoffeeShop
import retrofit2.HttpException
import java.io.IOException

/**
 * PagingSource for coffee shops
 * Handles pagination from API
 */
class CoffeeShopPagingSource(
    private val api: CoffeePeekApi,
    private val cityId: Int?
) : PagingSource<Int, CoffeeShop>() {
    
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CoffeeShop> {
        return try {
            val pageNumber = params.key ?: 1
            val pageSize = params.loadSize
            
            val response = api.getCoffeeShops(
                cityId = cityId,
                pageNumber = pageNumber,
                pageSize = pageSize
            )
            
            if (response.success && response.data != null) {
                val coffeeShops = response.data.content?.map { it.toDomain() } ?: emptyList()
                
                // Calculate next page key
                val nextKey = if (coffeeShops.size < pageSize) {
                    // No more pages
                    null
                } else {
                    // Load next page
                    pageNumber + 1
                }
                
                LoadResult.Page(
                    data = coffeeShops,
                    prevKey = if (pageNumber == 1) null else pageNumber - 1,
                    nextKey = nextKey
                )
            } else {
                LoadResult.Error(IOException(response.message ?: "Failed to load coffee shops"))
            }
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
    
    override fun getRefreshKey(state: PagingState<Int, CoffeeShop>): Int? {
        // Return the page number that should be loaded when refreshing
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}

