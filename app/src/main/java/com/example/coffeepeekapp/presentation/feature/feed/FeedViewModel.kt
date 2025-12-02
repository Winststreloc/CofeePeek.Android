package com.example.coffeepeekapp.presentation.feature.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val repository: CoffeeShopRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<FeedUiState>(FeedUiState.Loading)
    val uiState: StateFlow<FeedUiState> = _uiState.asStateFlow()

    init {
        loadCoffeeShops()
    }

    private fun loadCoffeeShops(cityId: Int? = null) {
        viewModelScope.launch {
            try {
                repository.getCoffeeShops(cityId = cityId).collect { shops ->
                    _uiState.value = FeedUiState.Success(shops)
                }
            } catch (e: Exception) {
                _uiState.value = FeedUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    /**
     * Reload coffee shops, optionally filtered by city
     */
    fun refresh(cityId: Int? = null) {
        _uiState.value = FeedUiState.Loading
        loadCoffeeShops(cityId)
    }
}

sealed class FeedUiState {
    data object Loading : FeedUiState()
    data class Success(val coffeeShops: List<CoffeeShop>) : FeedUiState()
    data class Error(val message: String) : FeedUiState()
}

