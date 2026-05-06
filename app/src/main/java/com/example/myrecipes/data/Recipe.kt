package com.example.myrecipes.data

data class Recipe(
    val id: Long,
    val name: String,
    val ingredients: String,
    val instructions: String,
    val cookingTime: Int,
    val difficulty: Difficulty = Difficulty.EASY
)

enum class Difficulty {
    EASY, MEDIUM, HARD
}