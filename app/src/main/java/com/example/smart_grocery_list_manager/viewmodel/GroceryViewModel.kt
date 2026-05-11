package com.example.smart_grocery_list_manager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smart_grocery_list_manager.model.GroceryItem
import com.example.smart_grocery_list_manager.repository.GroceryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GroceryViewModel(private val repository: GroceryRepository) : ViewModel() {
    val groceryItems = repository.getAllItems().stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = emptyList()
    )

    fun addItem(item: GroceryItem) = viewModelScope.launch {
        repository.insertItem(item)
    }

    fun updateItem(item: GroceryItem) = viewModelScope.launch {
        repository.updateItem(item)
    }

    fun deleteItem(item: GroceryItem) = viewModelScope.launch {
        repository.deleteItem(item)
    }
}
