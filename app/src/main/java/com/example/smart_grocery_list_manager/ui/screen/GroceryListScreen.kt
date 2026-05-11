package com.example.smart_grocery_list_manager.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_grocery_list_manager.model.GroceryItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroceryListScreen(
    items: List<GroceryItem>,
    onAddClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onToggleBought: (GroceryItem) -> Unit,
    onDeleteItem: (GroceryItem) -> Unit
) {
    val itemToDelete = remember { mutableStateOf<GroceryItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Smart Grocery List Manager") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Filled.Add, contentDescription = "Add item")
            }
        }
    ) { paddingValues ->
        if (items.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No grocery items yet.",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Tap the add button to create your first grocery item.",
                    fontSize = 16.sp
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                items(items) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable { onEditClick(item.id) },
                        colors = CardDefaults.cardColors(
                            containerColor = if (item.isBought) {
                                Color(0xFFE8F5E9)
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.name,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "Quantity: ${item.quantity}", fontSize = 16.sp)
                                Text(text = "Category: ${item.category}", fontSize = 16.sp)
                                Text(
                                    text = if (item.isBought) "Status: Bought" else "Status: Not bought",
                                    fontSize = 15.sp
                                )
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Checkbox(
                                    checked = item.isBought,
                                    onCheckedChange = { onToggleBought(item) }
                                )
                                IconButton(onClick = { onEditClick(item.id) }) {
                                    Icon(Icons.Filled.Edit, contentDescription = "Edit item")
                                }
                                IconButton(onClick = { itemToDelete.value = item }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Delete item")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (itemToDelete.value != null) {
        AlertDialog(
            onDismissRequest = { itemToDelete.value = null },
            title = { Text("Delete Item") },
            text = { Text("Are you sure you want to delete this grocery item?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteItem(itemToDelete.value!!)
                        itemToDelete.value = null
                    }
                ) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = { itemToDelete.value = null }) {
                    Text("No")
                }
            }
        )
    }
}
