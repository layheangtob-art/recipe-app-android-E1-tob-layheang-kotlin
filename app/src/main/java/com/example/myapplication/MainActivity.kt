package com.example.myapplication;

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.repository.MealRepository
import com.example.myapplication.navigation.NavGraph
import com.example.myapplication.ui.navigation.BottomNavigationBar
import com.example.myapplication.viewmodel.MealViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            // The repository creation might be better handled with dependency injection.
            val repository = MealRepository()
            val viewModel: MealViewModel = viewModel(
                factory = MealViewModel.MealViewModelFactory(repository)
            )

            // Determine if the bottom bar should be shown
            val showBottomBar = shouldShowBottomBar(navController)

            Scaffold(
                // Conditionally display the BottomNavigationBar
                bottomBar = {
                    if (showBottomBar) {
                        BottomNavigationBar(navController)
                    }
                }
            ) { padding ->
                NavGraph(
                    navController = navController,
                    viewModel = viewModel,
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

/**
 * A helper composable to determine if the bottom navigation bar should be shown
 * based on the current route.
 */
@Composable
private fun shouldShowBottomBar(navController: NavHostController): Boolean {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    // Define the routes where the bottom bar should be visible
    val bottomBarRoutes = setOf("home", "explore", "favorite", "mealDetail/{mealId}")
    return currentRoute in bottomBarRoutes
}
