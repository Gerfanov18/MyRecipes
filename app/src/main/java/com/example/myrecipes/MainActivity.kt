package com.example.myrecipes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myrecipes.navigation.Screen
import com.example.myrecipes.ui.screens.*
import com.example.myrecipes.ui.theme.MyRecipesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Використовуємо тему за замовчуванням (MyRecipesTheme)
            MyRecipesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Screen.RecipesList.route
                    ) {
                        // 1. Список рецептів
                        composable(Screen.RecipesList.route) {
                            RecipesListScreen(navController = navController)
                        }

                        // 2. Додавання нового
                        composable(Screen.AddRecipe.route) {
                            AddRecipeScreen(navController = navController, recipeId = null)
                        }

                        // 3. Деталі рецепту (з аргументом ID)
                        composable(
                            route = Screen.DetailsRecipe.route,
                            arguments = listOf(navArgument("recipeId") { type = NavType.LongType })
                        ) { backStackEntry ->
                            val recipeId = backStackEntry.arguments?.getLong("recipeId") ?: return@composable
                            DetailsRecipeScreen(navController = navController, recipeId = recipeId)
                        }

                        // 4. Редагування (з аргументом ID) - веде на той самий екран що й додавання
                        composable(
                            route = Screen.EditRecipe.route,
                            arguments = listOf(navArgument("recipeId") { type = NavType.LongType })
                        ) { backStackEntry ->
                            val recipeId = backStackEntry.arguments?.getLong("recipeId") ?: return@composable
                            AddRecipeScreen(navController = navController, recipeId = recipeId)
                        }
                    }
                }
            }
        }
    }
}