package dev.project.myrecipes

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.project.myrecipes.data.mock.SampleRecipes
import dev.project.myrecipes.data.prefs.AppPreferences
import dev.project.myrecipes.model.AppLanguage
import dev.project.myrecipes.model.ShoppingItem
import dev.project.myrecipes.model.ThemeMode
import dev.project.myrecipes.ui.navigation.BottomNavScreen
import dev.project.myrecipes.ui.screens.FavoritesScreen
import dev.project.myrecipes.ui.screens.HomeScreen
import dev.project.myrecipes.ui.screens.SettingsScreen
import dev.project.myrecipes.ui.screens.ShoppingListScreen
import dev.project.myrecipes.ui.screens.SplashScreen
import dev.project.myrecipes.ui.theme.MyRecipesTheme
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        val prefs = AppPreferences(newBase)
        val localized = createLocalizedContext(newBase, prefs.getLanguage())
        super.attachBaseContext(localized)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = AppPreferences(applicationContext)

        setContent {
            var themeMode by remember { mutableStateOf(prefs.getThemeMode()) }
            var language by remember { mutableStateOf(prefs.getLanguage()) }

            val baseContext = LocalContext.current
            val localizedContext = remember(language, baseContext) {
                createLocalizedContext(baseContext, language)
            }
            val localizedConfig = remember(localizedContext) {
                localizedContext.resources.configuration
            }

            val darkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            CompositionLocalProvider(
                LocalContext provides localizedContext,
                LocalConfiguration provides localizedConfig
            ) {
                MyRecipesTheme(darkTheme = darkTheme) {
                    CookMateApp(
                        prefs = prefs,
                        themeMode = themeMode,
                        language = language,
                        onThemeModeChange = { newMode ->
                            themeMode = newMode
                            prefs.setThemeMode(newMode)
                        },
                        onLanguageChange = { newLang ->
                            language = newLang
                            prefs.setLanguage(newLang)
                        }
                    )
                }
            }
        }
    }

    companion object {
        fun createLocalizedContext(base: Context, language: AppLanguage): Context {
            val locale = Locale.forLanguageTag(language.code)
            Locale.setDefault(locale)
            val config = Configuration(base.resources.configuration)
            config.setLocale(locale)
            return base.createConfigurationContext(config)
        }
    }
}

@Composable
private fun CookMateApp(
    prefs: AppPreferences,
    themeMode: ThemeMode,
    language: AppLanguage,
    onThemeModeChange: (ThemeMode) -> Unit,
    onLanguageChange: (AppLanguage) -> Unit
) {
    var showSplash by rememberSaveable { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen(onFinished = { showSplash = false })
        return
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    var favoriteIds by remember { mutableStateOf(prefs.getFavoriteIds()) }
    var shoppingItems by remember { mutableStateOf(prefs.getShoppingItems()) }

    fun toggleFavorite(recipeId: String) {
        val updated = if (favoriteIds.contains(recipeId)) {
            favoriteIds - recipeId
        } else {
            favoriteIds + recipeId
        }
        favoriteIds = updated
        prefs.setFavoriteIds(updated)
    }

    fun addShoppingItem(name: String) {
        val newItem = ShoppingItem(id = System.currentTimeMillis() + shoppingItems.size, name = name)
        val updated = listOf(newItem) + shoppingItems
        shoppingItems = updated
        prefs.setShoppingItems(updated)
    }

    fun addMultipleShoppingItems(names: List<String>) {
        val baseId = System.currentTimeMillis()
        val existingNames = shoppingItems.map { it.name.lowercase() }.toSet()
        val newEntries = names
            .filterNot { existingNames.contains(it.lowercase()) }
            .mapIndexed { idx, label -> ShoppingItem(id = baseId + idx, name = label) }
        val updated = newEntries + shoppingItems
        shoppingItems = updated
        prefs.setShoppingItems(updated)

        val message = context.getString(R.string.added_to_shopping_msg)
        scope.launch {
            snackbarHostState.showSnackbar(message)
        }
    }

    fun toggleShoppingItem(id: Long) {
        val updated = shoppingItems.map { item ->
            if (item.id == id) item.copy(isChecked = !item.isChecked) else item
        }
        shoppingItems = updated
        prefs.setShoppingItems(updated)
    }

    fun deleteShoppingItem(id: Long) {
        val updated = shoppingItems.filterNot { it.id == id }
        shoppingItems = updated
        prefs.setShoppingItems(updated)
    }

    fun clearCheckedShoppingItems() {
        val updated = shoppingItems.filterNot { it.isChecked }
        shoppingItems = updated
        prefs.setShoppingItems(updated)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            NavigationBar {
                BottomNavScreen.items.forEach { screen ->
                    NavigationBarItem(
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = screen.icon,
                                contentDescription = stringResource(screen.labelRes)
                            )
                        },
                        label = { Text(text = stringResource(screen.labelRes)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavScreen.Recipes.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavScreen.Recipes.route) {
                HomeScreen(
                    recipes = SampleRecipes.items,
                    favoriteIds = favoriteIds,
                    language = language,
                    onToggleFavorite = ::toggleFavorite,
                    onAddIngredientsToShopping = ::addMultipleShoppingItems
                )
            }
            composable(BottomNavScreen.Favorites.route) {
                FavoritesScreen(
                    recipes = SampleRecipes.items,
                    favoriteIds = favoriteIds,
                    language = language,
                    onToggleFavorite = ::toggleFavorite,
                    onAddIngredientsToShopping = ::addMultipleShoppingItems,
                    onNavigateToRecipes = {
                        navController.navigate(BottomNavScreen.Recipes.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            composable(BottomNavScreen.Shopping.route) {
                ShoppingListScreen(
                    items = shoppingItems,
                    onAddItem = ::addShoppingItem,
                    onToggleItem = ::toggleShoppingItem,
                    onDeleteItem = ::deleteShoppingItem,
                    onClearChecked = ::clearCheckedShoppingItems
                )
            }
            composable(BottomNavScreen.Settings.route) {
                SettingsScreen(
                    themeMode = themeMode,
                    language = language,
                    onThemeModeChange = onThemeModeChange,
                    onLanguageChange = onLanguageChange,
                    onReplaySplash = { showSplash = true }
                )
            }
        }
    }
}
