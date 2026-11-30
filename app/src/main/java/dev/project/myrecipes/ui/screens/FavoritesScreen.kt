package dev.project.myrecipes.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import dev.project.myrecipes.R
import dev.project.myrecipes.model.AppLanguage
import dev.project.myrecipes.model.RecipePreview
import dev.project.myrecipes.ui.components.EmptyStateView
import dev.project.myrecipes.ui.components.RecipeCard
import dev.project.myrecipes.ui.components.RecipeDetailDialog

@Composable
fun FavoritesScreen(
    recipes: List<RecipePreview>,
    favoriteIds: Set<String>,
    language: AppLanguage,
    onToggleFavorite: (String) -> Unit,
    onAddIngredientsToShopping: (List<String>) -> Unit,
    onNavigateToRecipes: () -> Unit,
    modifier: Modifier = Modifier
) {
    val favoriteRecipes = remember(recipes, favoriteIds) {
        recipes.filter { favoriteIds.contains(it.id) }
    }
    var selectedRecipe by remember { mutableStateOf<RecipePreview?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Text(
            text = stringResource(R.string.favorites_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        if (favoriteRecipes.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                EmptyStateView(
                    lottieRes = R.raw.lottie_empty_plate,
                    title = stringResource(R.string.favorites_empty_title),
                    subtitle = stringResource(R.string.favorites_empty_subtitle),
                    actionLabel = stringResource(R.string.favorites_go_explore),
                    onAction = onNavigateToRecipes
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 14.dp, bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favoriteRecipes, key = { it.id }) { recipe ->
                    RecipeCard(
                        recipe = recipe,
                        isFavorite = true,
                        onToggleFavorite = { onToggleFavorite(recipe.id) },
                        onClick = { selectedRecipe = recipe }
                    )
                }
            }
        }
    }

    selectedRecipe?.let { recipe ->
        RecipeDetailDialog(
            recipe = recipe,
            language = language,
            isSurpriseMode = false,
            onDismiss = { selectedRecipe = null },
            onAddIngredientsToShopping = onAddIngredientsToShopping
        )
    }
}
