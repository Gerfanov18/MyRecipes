package com.example.myrecipes.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myrecipes.data.Difficulty
import com.example.myrecipes.data.Recipe
import com.example.myrecipes.data.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipeViewModel : ViewModel() {

    private val _recipes = MutableStateFlow<List<Recipe>>(RecipeRepository.getRecipes())
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private val _currentRecipe = MutableStateFlow<Recipe?>(null)
    val currentRecipe: StateFlow<Recipe?> = _currentRecipe.asStateFlow()

    fun loadRecipeById(id: Long) {
        _currentRecipe.value = RecipeRepository.getRecipeById(id)
    }

    fun addRecipe(
        name: String,
        ingredients: String,
        instructions: String,
        cookingTime: Int,
        difficulty: Difficulty = Difficulty.EASY
    ) {
        val newRecipe = Recipe(
            id = RecipeRepository.getNextId(),
            name = name,
            ingredients = ingredients,
            instructions = instructions,
            cookingTime = cookingTime,
            difficulty = difficulty
        )
        RecipeRepository.addRecipe(newRecipe)
        _recipes.value = RecipeRepository.getRecipes()
    }

    fun updateRecipe(
        id: Long,
        name: String,
        ingredients: String,
        instructions: String,
        cookingTime: Int,
        difficulty: Difficulty
    ) {
        val updatedRecipe = Recipe(
            id = id,
            name = name,
            ingredients = ingredients,
            instructions = instructions,
            cookingTime = cookingTime,
            difficulty = difficulty
        )
        RecipeRepository.updateRecipe(updatedRecipe)
        _recipes.value = RecipeRepository.getRecipes()
        _currentRecipe.value = updatedRecipe
    }

    fun deleteRecipe(id: Long) {
        RecipeRepository.deleteRecipe(id)
        _recipes.value = RecipeRepository.getRecipes()
    }

    fun clearCurrentRecipe() {
        _currentRecipe.value = null
    }
}