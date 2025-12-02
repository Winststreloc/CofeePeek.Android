package com.example.coffeepeekapp.di

import com.example.coffeepeekapp.data.remote.CoffeeShopRepositoryImpl
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCoffeeShopRepository(
        repositoryImpl: CoffeeShopRepositoryImpl
    ): CoffeeShopRepository {
        return repositoryImpl
    }
}

