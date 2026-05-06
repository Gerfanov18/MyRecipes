package com.example.myrecipes.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.myrecipes.data.Difficulty
import com.example.myrecipes.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(
    navController: NavController,
    viewModel: RecipeViewModel = viewModel(),
    recipeId: Long? = null
) {
    var name by remember { mutableStateOf("") }
    var ingredients by remember { mutableStateOf("") }
    var instructions by remember { mutableStateOf("") }
    var cookingTime by remember { mutableStateOf("") }
    var selectedDifficulty by remember { mutableStateOf(Difficulty.EASY) }

    val currentRecipe by viewModel.currentRecipe.collectAsState()

    LaunchedEffect(recipeId) {
        if (recipeId != null) {
            viewModel.loadRecipeById(recipeId)
        }
    }

    LaunchedEffect(currentRecipe) {
        currentRecipe?.let { recipe ->
            name = recipe.name
            ingredients = recipe.ingredients
            instructions = recipe.instructions
            cookingTime = recipe.cookingTime.toString()
            selectedDifficulty = recipe.difficulty
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (recipeId == null) "Новий рецепт" else "Редагувати рецепт",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63)
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Назва рецепту") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = ingredients,
                onValueChange = { ingredients = it },
                label = { Text("Інгредієнти") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            OutlinedTextField(
                value = instructions,
                onValueChange = { instructions = it },
                label = { Text("Інструкції") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 5
            )

            OutlinedTextField(
                value = cookingTime,
                onValueChange = { cookingTime = it },
                label = { Text("Час приготування (хв)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Text("Складність", fontSize = 16.sp, fontWeight = FontWeight.Medium)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DifficultyButton(
                    label = "Легко",
                    selected = selectedDifficulty == Difficulty.EASY,
                    modifier = Modifier.weight(1f),  // ✅ ДОДАНО: weight тут
                    onClick = { selectedDifficulty = Difficulty.EASY }
                )
                DifficultyButton(
                    label = "Середньо",
                    selected = selectedDifficulty == Difficulty.MEDIUM,
                    modifier = Modifier.weight(1f),  // ✅ ДОДАНО: weight тут
                    onClick = { selectedDifficulty = Difficulty.MEDIUM }
                )
                DifficultyButton(
                    label = "Складно",
                    selected = selectedDifficulty == Difficulty.HARD,
                    modifier = Modifier.weight(1f),  // ✅ ДОДАНО: weight тут
                    onClick = { selectedDifficulty = Difficulty.HARD }
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        navController.popBackStack()
                        viewModel.clearCurrentRecipe()
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("Скасувати")
                }

                Button(
                    onClick = {
                        if (name.isNotBlank() && cookingTime.isNotBlank()) {
                            val time = cookingTime.toIntOrNull() ?: 0
                            if (recipeId == null) {
                                viewModel.addRecipe(name, ingredients, instructions, time, selectedDifficulty)
                            } else {
                                viewModel.updateRecipe(recipeId, name, ingredients, instructions, time, selectedDifficulty)
                            }
                            navController.popBackStack()
                            viewModel.clearCurrentRecipe()
                        }
                    },
                    modifier = Modifier.weight(1f),
                    enabled = name.isNotBlank() && cookingTime.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63))
                ) {
                    Text("Зберегти")
                }
            }
        }
    }
}


@Composable
fun DifficultyButton(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,  // ← modifier БЕЗ weight
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,  // ← Просто modifier, БЕЗ .weight()
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) Color(0xFFE91E63) else Color.LightGray
        )
    ) {
        Text(label, fontSize = 12.sp)
    }
}