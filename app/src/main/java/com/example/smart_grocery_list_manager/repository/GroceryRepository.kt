package com.example.smart_grocery_list_manager.repository

import com.example.smart_grocery_list_manager.data.local.GroceryItemDao
import com.example.smart_grocery_list_manager.model.GroceryItem
import kotlinx.coroutines.flow.Flow

class GroceryRepository(private val groceryItemDao: GroceryItemDao) {
    fun getAllItems(): Flow<List<GroceryItem>> = groceryItemDao.getAllItems()

    suspend fun insertItem(item: GroceryItem) {
        groceryItemDao.insertItem(item)
    }

    suspend fun updateItem(item: GroceryItem) {
        groceryItemDao.updateItem(item)
    }

    suspend fun deleteItem(item: GroceryItem) {
        groceryItemDao.deleteItem(item)
    }
}
