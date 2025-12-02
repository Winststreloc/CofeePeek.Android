package com.example.coffeepeekapp.di

import android.content.Context
import androidx.room.Room
import com.example.coffeepeekapp.data.local.CoffeeShopLocalDataSource
import com.example.coffeepeekapp.data.local.dao.CoffeeShopDao
import com.example.coffeepeekapp.data.local.database.CoffeePeekDatabase
import com.example.coffeepeekapp.data.repository.CoffeeShopRepositoryImpl
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCoffeePeekDatabase(
        @ApplicationContext context: Context
    ): CoffeePeekDatabase {
        return Room.databaseBuilder(
            context,
            CoffeePeekDatabase::class.java,
            CoffeePeekDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration() // For development - remove in production
            .build()
    }
    
    @Provides
    @Singleton
    fun provideCoffeeShopDao(
        database: CoffeePeekDatabase
    ): CoffeeShopDao {
        return database.coffeeShopDao()
    }
    
    @Provides
    @Singleton
    fun provideCoffeeShopLocalDataSource(
        dao: CoffeeShopDao
    ): CoffeeShopLocalDataSource {
        return CoffeeShopLocalDataSource(dao)
    }

    @Provides
    @Singleton
    fun provideCoffeeShopRepository(
        repositoryImpl: CoffeeShopRepositoryImpl
    ): CoffeeShopRepository {
        return repositoryImpl
    }
}
