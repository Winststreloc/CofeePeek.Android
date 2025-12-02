package com.example.coffeepeekapp.presentation.feature.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coffeepeekapp.domain.model.CoffeeShop
import com.example.coffeepeekapp.domain.usecase.GetCoffeeShopByIdUseCase
import com.example.coffeepeekapp.domain.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getCoffeeShopByIdUseCase: GetCoffeeShopByIdUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()
    
    fun loadCoffeeShop(shopId: Int) {
        viewModelScope.launch {
            getCoffeeShopByIdUseCase(shopId).collect { result ->
                _uiState.value = when (result) {
                    is Result.Loading -> DetailUiState.Loading
                    is Result.Success -> DetailUiState.Success(result.data)
                    is Result.Error -> DetailUiState.Error(result.message)
                }
            }
        }
    }
}

sealed class DetailUiState {
    data object Loading : DetailUiState()
    data class Success(val coffeeShop: CoffeeShop) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

