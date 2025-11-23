package com.sarthak.nutriscan.presentation.result

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sarthak.nutriscan.data.repository.ProductRepository
import com.sarthak.nutriscan.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ProductUiState {
    data object Loading : ProductUiState()
    data class Success(val product: Product, val isStarred: Boolean) : ProductUiState()
    data class Error(val message: String) : ProductUiState()
}

class ResultViewModel(
    private val repository: ProductRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()
    
    fun loadProduct(barcode: String) {
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            
            val result = repository.getProduct(barcode)
            
            result.fold(
                onSuccess = { product ->
                    // Save to history automatically
                    repository.saveToHistory(product)
                    
                    // Check if starred
                    val isStarred = repository.isItemStarred(barcode)
                    
                    _uiState.value = ProductUiState.Success(product, isStarred)
                },
                onFailure = { exception ->
                    _uiState.value = ProductUiState.Error(
                        exception.message ?: "Failed to load product"
                    )
                }
            )
        }
    }
    
    fun toggleStar(barcode: String) {
        viewModelScope.launch {
            repository.toggleStar(barcode)
            
            // Refresh starred status
            val currentState = _uiState.value
            if (currentState is ProductUiState.Success) {
                _uiState.value = currentState.copy(isStarred = !currentState.isStarred)
            }
        }
    }
}

class ResultViewModelFactory(
    private val repository: ProductRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ResultViewModel::class.java)) {
            return ResultViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
