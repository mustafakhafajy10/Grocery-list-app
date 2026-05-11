package com.example.smart_grocery_list_manager.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.smart_grocery_list_manager.data.local.GroceryDatabase
import com.example.smart_grocery_list_manager.repository.GroceryRepository

class GroceryViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GroceryViewModel::class.java)) {
            val dao = GroceryDatabase.getDatabase(context).groceryItemDao()
            val repository = GroceryRepository(dao)
            @Suppress("UNCHECKED_CAST")
            return GroceryViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
