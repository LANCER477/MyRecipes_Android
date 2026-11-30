package dev.project.myrecipes.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import dev.project.myrecipes.R

sealed class BottomNavScreen(
    val route: String,
    @param:StringRes val labelRes: Int,
    val icon: ImageVector
) {
    data object Recipes : BottomNavScreen("recipes", R.string.nav_recipes, Icons.Default.RestaurantMenu)
    data object Favorites : BottomNavScreen("favorites", R.string.nav_favorites, Icons.Default.Favorite)
    data object Shopping : BottomNavScreen("shopping", R.string.nav_shopping, Icons.Default.ShoppingCart)
    data object Settings : BottomNavScreen("settings", R.string.nav_settings, Icons.Default.Settings)

    companion object {
        val items = listOf(Recipes, Favorites, Shopping, Settings)
    }
}
