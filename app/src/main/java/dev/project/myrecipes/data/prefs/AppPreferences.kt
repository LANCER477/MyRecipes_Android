package dev.project.myrecipes.data.prefs

import android.content.Context
import dev.project.myrecipes.model.AppLanguage
import dev.project.myrecipes.model.ShoppingItem
import dev.project.myrecipes.model.ThemeMode

class AppPreferences(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getThemeMode(): ThemeMode {
        val saved = prefs.getString(KEY_THEME_MODE, ThemeMode.SYSTEM.name)
        return runCatching { ThemeMode.valueOf(saved ?: ThemeMode.SYSTEM.name) }
            .getOrDefault(ThemeMode.SYSTEM)
    }

    fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME_MODE, mode.name).apply()
    }

    fun getLanguage(): AppLanguage {
        return AppLanguage.fromCode(prefs.getString(KEY_LANGUAGE, AppLanguage.UK.code))
    }

    fun setLanguage(language: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE, language.code).apply()
    }

    fun getFavoriteIds(): Set<String> {
        return prefs.getStringSet(KEY_FAVORITES, emptySet())?.toSet() ?: emptySet()
    }

    fun setFavoriteIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_FAVORITES, ids).apply()
    }

    fun getShoppingItems(): List<ShoppingItem> {
        val raw = prefs.getString(KEY_SHOPPING_ITEMS, null) ?: return emptyList()
        if (raw.isBlank()) return emptyList()
        return raw.split(ITEM_DELIMITER).mapNotNull { entry ->
            val parts = entry.split(FIELD_DELIMITER)
            if (parts.size == 3) {
                val id = parts[0].toLongOrNull() ?: return@mapNotNull null
                val checked = parts[1] == "1"
                val name = parts[2]
                ShoppingItem(id = id, name = name, isChecked = checked)
            } else {
                null
            }
        }
    }

    fun setShoppingItems(items: List<ShoppingItem>) {
        val serialized = items.joinToString(ITEM_DELIMITER) { item ->
            val cleanName = item.name.replace(ITEM_DELIMITER, " ").replace(FIELD_DELIMITER, " ")
            "${item.id}$FIELD_DELIMITER${if (item.isChecked) "1" else "0"}$FIELD_DELIMITER$cleanName"
        }
        prefs.edit().putString(KEY_SHOPPING_ITEMS, serialized).apply()
    }

    companion object {
        private const val PREFS_NAME = "cookmate_prefs"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_LANGUAGE = "app_language"
        private const val KEY_FAVORITES = "favorite_recipe_ids"
        private const val KEY_SHOPPING_ITEMS = "shopping_items"
        private const val ITEM_DELIMITER = "\u001E"
        private const val FIELD_DELIMITER = "\u001F"
    }
}
