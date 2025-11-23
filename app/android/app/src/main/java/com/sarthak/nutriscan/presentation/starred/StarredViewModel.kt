package com.sarthak.nutriscan.presentation.starred

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sarthak.nutriscan.data.local.entity.ScannedItemEntity
import com.sarthak.nutriscan.data.repository.ProductRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StarredViewModel(
    private val repository: ProductRepository
) : ViewModel() {
    
    val starredItems: StateFlow<List<ScannedItemEntity>> = repository.getStarredItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    fun removeFromStarred(barcode: String) {
        viewModelScope.launch {
            repository.toggleStar(barcode)
        }
    }
}

class StarredViewModelFactory(
    private val repository: ProductRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(StarredViewModel::class.java)) {
            return StarredViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
