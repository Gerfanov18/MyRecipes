package com.example.myrecipes.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
fun DetailsRecipeScreen(
    navController: NavController,
    viewModel: RecipeViewModel = viewModel(),
    recipeId: Long
) {
    val recipe by viewModel.currentRecipe.collectAsState()

    LaunchedEffect(recipeId) {
        viewModel.loadRecipeById(recipeId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Деталі рецепту", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63)
                )
            )
        }
    ) { paddingValues ->
        recipe?.let { currentRecipe ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Заголовок
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F5))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = currentRecipe.name,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = getDifficultyText(currentRecipe.difficulty),
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }

                // Деталі
                DetailCard("Інгредієнти", currentRecipe.ingredients)
                DetailCard("Час приготування", "${currentRecipe.cookingTime} хвилин")
                DetailCard("Складність", getDifficultyLabel(currentRecipe.difficulty))
                DetailCard("Інструкції", currentRecipe.instructions)

                Spacer(modifier = Modifier.weight(1f))

                // Кнопки
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { navController.navigate("edit_recipe/$recipeId") },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
                    ) {
                        Text("Редагувати")
                    }

                    Button(
                        onClick = {
                            viewModel.deleteRecipe(recipeId)
                            navController.popBackStack()
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336))
                    ) {
                        Text("Видалити")
                    }
                }
            }
        }
    }
}

@Composable
fun DetailCard(title: String, content: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 14.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = content, fontSize = 16.sp, color = Color.Black)
        }
    }
}

fun getDifficultyLabel(difficulty: Difficulty): String {
    return when (difficulty) {
        Difficulty.EASY -> "ЛЕГКО"
        Difficulty.MEDIUM -> "СЕРЕДНЬО"
        Difficulty.HARD -> "СКЛАДНО"
    }
}