package com.example.myrecipes.navigation

sealed class Screen(val route: String) {
    object RecipesList : Screen("recipes_list")
    object AddRecipe : Screen("add_recipe")
    object DetailsRecipe : Screen("details_recipe/{recipeId}") {
        fun createRoute(recipeId: Long) = "details_recipe/$recipeId"
    }
    object EditRecipe : Screen("edit_recipe/{recipeId}") {
        fun createRoute(recipeId: Long) = "edit_recipe/$recipeId"
    }
}