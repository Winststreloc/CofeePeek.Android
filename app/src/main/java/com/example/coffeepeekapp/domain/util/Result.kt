package com.example.coffeepeekapp.domain.util

/**
 * Unified result wrapper for handling success/error states
 * Used across the app for consistent error handling
 */
sealed class Result<out T> {
    /**
     * Represents successful operation with data
     */
    data class Success<T>(val data: T) : Result<T>()
    
    /**
     * Represents an error state with exception
     */
    data class Error(val exception: Throwable) : Result<Nothing>() {
        val message: String
            get() = exception.message ?: "Unknown error"
    }
    
    /**
     * Represents loading state
     */
    data object Loading : Result<Nothing>()
    
    /**
     * Returns true if result is Success
     */
    val isSuccess: Boolean
        get() = this is Success
    
    /**
     * Returns true if result is Error
     */
    val isError: Boolean
        get() = this is Error
    
    /**
     * Returns true if result is Loading
     */
    val isLoading: Boolean
        get() = this is Loading
    
    /**
     * Gets data if result is Success, null otherwise
     */
    fun getOrNull(): T? = when (this) {
        is Success -> data
        else -> null
    }
    
    /**
     * Gets data if result is Success, throws exception otherwise
     */
    fun getOrThrow(): T = when (this) {
        is Success -> data
        is Error -> throw exception
        is Loading -> throw IllegalStateException("Result is still loading")
    }
    
    /**
     * Maps the data if result is Success
     */
    fun <R> map(transform: (T) -> R): Result<R> = when (this) {
        is Success -> Success(transform(data))
        is Error -> this
        is Loading -> this
    }
}

/**
 * Extension function to convert Result to Flow
 */
fun <T> Result<T>.toFlow(): kotlinx.coroutines.flow.Flow<Result<T>> {
    return kotlinx.coroutines.flow.flowOf(this)
}

