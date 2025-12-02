package com.example.coffeepeekapp.presentation.feature.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.usecase.GetCoffeeShopsPagedUseCase
import com.example.coffeepeekapp.domain.usecase.RefreshCoffeeShopsUseCase
import com.example.coffeepeekapp.domain.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val getCoffeeShopsPagedUseCase: GetCoffeeShopsPagedUseCase,
    private val refreshCoffeeShopsUseCase: RefreshCoffeeShopsUseCase
) : ViewModel() {
    
    // Selected city ID for filtering
    private val _selectedCityId = MutableStateFlow<Int?>(null)
    val selectedCityId: StateFlow<Int?> = _selectedCityId.asStateFlow()
    
    // Paging data flow - automatically updates when cityId changes
    val coffeeShopsPaged: Flow<PagingData<CoffeeShop>> = _selectedCityId
        .flatMapLatest { cityId ->
            getCoffeeShopsPagedUseCase(cityId)
        }
        .cachedIn(viewModelScope)
    
    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    /**
     * Set city filter
     */
    fun setCityFilter(cityId: Int?) {
        _selectedCityId.value = cityId
    }
    
    /**
     * Clear city filter
     */
    fun clearCityFilter() {
        _selectedCityId.value = null
    }
    
    /**
     * Refresh coffee shops
     */
    fun refresh() {
        viewModelScope.launch {
            if (_isRefreshing.value) return@launch // Prevent multiple simultaneous refreshes
            
            _isRefreshing.value = true
            _errorMessage.value = null
            try {
                refreshCoffeeShopsUseCase(_selectedCityId.value).collect { result ->
                    when (result) {
                        is Result.Loading -> {
                            // Keep showing existing data while refreshing
                        }
                        is Result.Success -> {
                            // Data will be updated automatically via Paging
                        }
                        is Result.Error -> {
                            _errorMessage.value = result.message
                        }
                    }
                }
            } finally {
                _isRefreshing.value = false
            }
        }
    }
    
    /**
     * Clear error message
     */
    fun clearError() {
        _errorMessage.value = null
    }
}
