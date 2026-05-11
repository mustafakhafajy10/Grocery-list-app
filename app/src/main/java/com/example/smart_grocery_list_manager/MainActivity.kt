package com.example.smart_grocery_list_manager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.smart_grocery_list_manager.ui.screen.GroceryFormScreen
import com.example.smart_grocery_list_manager.ui.screen.GroceryListScreen
import com.example.smart_grocery_list_manager.ui.theme.Smart_Grocery_List_ManagerTheme
import com.example.smart_grocery_list_manager.viewmodel.GroceryViewModel
import com.example.smart_grocery_list_manager.viewmodel.GroceryViewModelFactory

private const val LIST_ROUTE = "groceryList"
private const val ADD_ROUTE = "addItem"
private const val EDIT_ROUTE = "editItem/{itemId}"

class MainActivity : ComponentActivity() {
    private val groceryViewModel: GroceryViewModel by viewModels {
        GroceryViewModelFactory(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val groceryItems = groceryViewModel.groceryItems.collectAsState()

            Smart_Grocery_List_ManagerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GroceryNavigation(
                        items = groceryItems.value,
                        groceryViewModel = groceryViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
fun GroceryNavigation(
    items: List<com.example.smart_grocery_list_manager.model.GroceryItem>,
    groceryViewModel: GroceryViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LIST_ROUTE,
        modifier = modifier
    ) {
        composable(LIST_ROUTE) {
            GroceryListScreen(
                items = items,
                onAddClick = { navController.navigate(ADD_ROUTE) },
                onEditClick = { itemId -> navController.navigate("editItem/$itemId") },
                onToggleBought = { item ->
                    groceryViewModel.updateItem(item.copy(isBought = !item.isBought))
                },
                onDeleteItem = { item -> groceryViewModel.deleteItem(item) }
            )
        }

        composable(ADD_ROUTE) {
            GroceryFormScreen(
                screenTitle = "Add Grocery Item",
                groceryItem = null,
                onSaveItem = { item ->
                    groceryViewModel.addItem(item)
                    navController.popBackStack()
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = EDIT_ROUTE,
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: 0
            val selectedItem = items.firstOrNull { it.id == itemId }

            GroceryFormScreen(
                screenTitle = "Edit Grocery Item",
                groceryItem = selectedItem,
                onSaveItem = { item ->
                    groceryViewModel.updateItem(item)
                    navController.popBackStack()
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
