package com.example.coffeepeekapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.coffeepeekapp.domain.model.Address
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.model.Schedule
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class MockCoffeeShopRepository @Inject constructor() : CoffeeShopRepository {
    
    private val mockShops = listOf(
        CoffeeShop(
            id = 1,
            name = "Espresso Lab",
            description = "A great place for specialty coffee lovers. We offer a variety of beans from around the world.",
            address = Address("New York", "5th Avenue", "101", 40.7128, -74.0060),
            photoUrls = listOf("https://images.unsplash.com/photo-1509042239860-f550ce710b93"),
            schedules = listOf(Schedule(1, "08:00", "20:00", false))
        ),
        CoffeeShop(
            id = 2,
            name = "Brew & Co",
            description = "Cozy place for work and study. Free Wi-Fi and power outlets available.",
            address = Address("Brooklyn", "Main St", "22", 40.6782, -73.9442),
            photoUrls = listOf("https://images.unsplash.com/photo-1497935586351-b67a49e012bf"),
            schedules = listOf(Schedule(1, "09:00", "22:00", false))
        ),
        CoffeeShop(
            id = 3,
            name = "Morning Roast",
            description = "Start your day with our freshly roasted coffee.",
            address = Address("San Francisco", "Market St", "500", 37.7749, -122.4194),
            photoUrls = listOf("https://images.unsplash.com/photo-1495474472287-4d71bcdd2085"),
            schedules = listOf(Schedule(1, "07:00", "18:00", false))
        )
    )
    
    override fun getCoffeeShopsPaged(cityId: Int?): Flow<PagingData<CoffeeShop>> {
        // For mock, return all shops as single page
        return Pager(
            config = PagingConfig(pageSize = 10),
            pagingSourceFactory = {
                object : androidx.paging.PagingSource<Int, CoffeeShop>() {
                    override suspend fun load(params: androidx.paging.PagingSource.LoadParams<Int>): androidx.paging.PagingSource.LoadResult<Int, CoffeeShop> {
                        delay(500) // Simulate network delay
                        return androidx.paging.PagingSource.LoadResult.Page(
                            data = mockShops,
                            prevKey = null,
                            nextKey = null
                        )
                    }
                    
                    override fun getRefreshKey(state: androidx.paging.PagingState<Int, CoffeeShop>): Int? = null
                }
            }
        ).flow
    }
    override fun getCoffeeShops(cityId: Int?): Flow<List<CoffeeShop>> = flow {
        // Simulating network delay
        kotlinx.coroutines.delay(1000)
        emit(
            listOf(
                CoffeeShop(
                    id = 1,
                    name = "Espresso Lab",
                    description = "A great place for specialty coffee lovers. We offer a variety of beans from around the world.",
                    address = Address("New York", "5th Avenue", "101", 40.7128, -74.0060),
                    photoUrls = listOf("https://images.unsplash.com/photo-1509042239860-f550ce710b93"),
                    schedules = listOf(Schedule(1, "08:00", "20:00", false))
                ),
                CoffeeShop(
                    id = 2,
                    name = "Brew & Co",
                    description = "Cozy place for work and study. Free Wi-Fi and power outlets available.",
                    address = Address("Brooklyn", "Main St", "22", 40.6782, -73.9442),
                    photoUrls = listOf("https://images.unsplash.com/photo-1497935586351-b67a49e012bf"),
                    schedules = listOf(Schedule(1, "09:00", "22:00", false))
                ),
                 CoffeeShop(
                    id = 3,
                    name = "Morning Roast",
                    description = "Start your day with our freshly roasted coffee.",
                    address = Address("San Francisco", "Market St", "500", 37.7749, -122.4194),
                    photoUrls = listOf("https://images.unsplash.com/photo-1495474472287-4d71bcdd2085"),
                    schedules = listOf(Schedule(1, "07:00", "18:00", false))
                )
            )
        )
    }
    
    override suspend fun refreshCoffeeShops(cityId: Int?) {
        // Mock implementation - just simulate network delay
        kotlinx.coroutines.delay(500)
        // In a real mock, you might want to update some internal state
        // For now, this is just a placeholder
    }
}

