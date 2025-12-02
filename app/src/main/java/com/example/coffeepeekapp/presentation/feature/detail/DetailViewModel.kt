package com.example.coffeepeekapp.presentation.feature.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.repository.CoffeeShopRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: CoffeeShopRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()
    
    fun loadCoffeeShop(shopId: Int) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                // For now, we'll get all shops and find the one with matching ID
                // In a real app, you'd have a getCoffeeShopById method in the repository
                val shops = repository.getCoffeeShops()
                    .catch { e ->
                        if (e is CancellationException) throw e
                        throw e
                    }
                    .first()
                
                val shop = shops.find { it.id == shopId }
                if (shop != null) {
                    _uiState.value = DetailUiState.Success(shop)
                } else {
                    _uiState.value = DetailUiState.Error("Coffee shop not found")
                }
            } catch (e: CancellationException) {
                // Re-throw cancellation to respect coroutine cancellation
                throw e
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}

sealed class DetailUiState {
    data object Loading : DetailUiState()
    data class Success(val coffeeShop: CoffeeShop) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

