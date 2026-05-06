package com.example.myrecipes.data

object RecipeRepository {
    private val _recipes = mutableListOf(
        Recipe(
            id = 1,
            name = "Паста Карбонара",
            ingredients = "Паста, яйця, бекон, пармезан",
            instructions = "1. Відварити пасту\n2. Смажити бекон\n3. Змішати",
            cookingTime = 25,
            difficulty = Difficulty.EASY
        ),
        Recipe(
            id = 2,
            name = "Цезар з куркою",
            ingredients = "Курка, салат, сухарики, соус",
            instructions = "1. Смажити курку\n2. Нарізати салат\n3. Змішати",
            cookingTime = 15,
            difficulty = Difficulty.EASY
        )
    )

    fun getRecipes(): List<Recipe> = _recipes.toList()

    fun getRecipeById(id: Long): Recipe? = _recipes.find { it.id == id }

    fun addRecipe(recipe: Recipe) {
        _recipes.add(recipe)
    }

    fun updateRecipe(updatedRecipe: Recipe) {
        val index = _recipes.indexOfFirst { it.id == updatedRecipe.id }
        if (index != -1) {
            _recipes[index] = updatedRecipe
        }
    }

    fun deleteRecipe(id: Long) {
        _recipes.removeAll { it.id == id }
    }

    fun getNextId(): Long = (_recipes.maxOfOrNull { it.id } ?: 0) + 1
}