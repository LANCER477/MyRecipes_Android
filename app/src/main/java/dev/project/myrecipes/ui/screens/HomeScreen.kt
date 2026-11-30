package dev.project.myrecipes.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.project.myrecipes.R
import dev.project.myrecipes.model.AppLanguage
import dev.project.myrecipes.model.RecipeCategory
import dev.project.myrecipes.model.RecipePreview
import dev.project.myrecipes.ui.components.CookMateLottieAnimation
import dev.project.myrecipes.ui.components.EmptyStateView
import dev.project.myrecipes.ui.components.RecipeCard
import dev.project.myrecipes.ui.components.RecipeDetailDialog

@Composable
fun HomeScreen(
    recipes: List<RecipePreview>,
    favoriteIds: Set<String>,
    language: AppLanguage,
    onToggleFavorite: (String) -> Unit,
    onAddIngredientsToShopping: (List<String>) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf(RecipeCategory.ALL) }
    var activeDialogRecipe by remember { mutableStateOf<RecipePreview?>(null) }
    var isSurpriseDialog by remember { mutableStateOf(false) }

    val filteredRecipes = remember(recipes, searchQuery, selectedCategory, language) {
        recipes.filter { recipe ->
            val matchesCategory = selectedCategory == RecipeCategory.ALL || recipe.category == selectedCategory
            val query = searchQuery.trim().lowercase()
            if (query.isEmpty()) {
                matchesCategory
            } else {
                val title = context.getString(recipe.titleRes).lowercase()
                val desc = context.getString(recipe.descriptionRes).lowercase()
                val ingredientMatch = recipe.ingredients.any {
                    it.localizedName(language).lowercase().contains(query)
                }
                matchesCategory && (title.contains(query) || desc.contains(query) || ingredientMatch)
            }
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(R.string.home_greeting),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // Search Bar
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(text = stringResource(R.string.search_placeholder)) },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Search, contentDescription = null)
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = null)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp)
            )
        }

        // Interactive Surprise Me Banner with Lottie Animation #3
        item {
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (recipes.isNotEmpty()) {
                            isSurpriseDialog = true
                            activeDialogRecipe = recipes.random()
                        }
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CookMateLottieAnimation(
                        rawRes = R.raw.lottie_surprise_sparkle,
                        modifier = Modifier.size(68.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.btn_surprise_me),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = stringResource(R.string.surprise_banner_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }

        // Category Filter Chips
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(RecipeCategory.entries) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(text = stringResource(category.labelRes)) }
                    )
                }
            }
        }

        // Section Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.section_featured),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = stringResource(R.string.section_found_count, filteredRecipes.size),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (filteredRecipes.isEmpty()) {
            item {
                EmptyStateView(
                    lottieRes = R.raw.lottie_empty_plate,
                    title = stringResource(R.string.empty_search_title),
                    subtitle = stringResource(R.string.empty_search_subtitle),
                    actionLabel = stringResource(R.string.btn_reset_filters),
                    onAction = {
                        searchQuery = ""
                        selectedCategory = RecipeCategory.ALL
                    }
                )
            }
        } else {
            items(filteredRecipes, key = { it.id }) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    isFavorite = favoriteIds.contains(recipe.id),
                    onToggleFavorite = { onToggleFavorite(recipe.id) },
                    onClick = {
                        isSurpriseDialog = false
                        activeDialogRecipe = recipe
                    }
                )
            }
        }
    }

    activeDialogRecipe?.let { recipe ->
        RecipeDetailDialog(
            recipe = recipe,
            language = language,
            isSurpriseMode = isSurpriseDialog,
            onDismiss = { activeDialogRecipe = null },
            onAddIngredientsToShopping = onAddIngredientsToShopping,
            onPickAnother = if (isSurpriseDialog && recipes.size > 1) {
                {
                    val other = recipes.filter { it.id != recipe.id }.random()
                    activeDialogRecipe = other
                }
            } else {
                null
            }
        )
    }
}
