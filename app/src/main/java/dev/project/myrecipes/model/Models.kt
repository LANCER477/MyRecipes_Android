package dev.project.myrecipes.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import dev.project.myrecipes.R

enum class ThemeMode {
    SYSTEM, LIGHT, DARK
}

enum class AppLanguage(val code: String, @param:StringRes val labelRes: Int) {
    UK("uk", R.string.lang_uk),
    RU("ru", R.string.lang_ru),
    EN("en", R.string.lang_en);

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: UK
    }
}

enum class RecipeCategory(@param:StringRes val labelRes: Int) {
    ALL(R.string.category_all),
    BREAKFAST(R.string.category_breakfast),
    MAIN(R.string.category_main),
    SOUP(R.string.category_soup),
    DESSERT(R.string.category_dessert)
}

data class IngredientItem(
    val nameUk: String,
    val nameRu: String,
    val nameEn: String,
    val baseAmount: Double,
    val unitUk: String,
    val unitRu: String,
    val unitEn: String
) {
    fun localizedName(lang: AppLanguage): String = when (lang) {
        AppLanguage.UK -> nameUk
        AppLanguage.RU -> nameRu
        AppLanguage.EN -> nameEn
    }

    fun localizedUnit(lang: AppLanguage): String = when (lang) {
        AppLanguage.UK -> unitUk
        AppLanguage.RU -> unitRu
        AppLanguage.EN -> unitEn
    }

    fun formattedForServings(servings: Int, defaultServings: Int, lang: AppLanguage): String {
        val scaled = baseAmount * (servings.toDouble() / defaultServings.toDouble())
        val formattedNumber = if (scaled % 1.0 == 0.0) {
            scaled.toInt().toString()
        } else {
            String.format("%.1f", scaled).trimEnd('0').trimEnd('.')
        }
        return "${localizedName(lang)} — $formattedNumber ${localizedUnit(lang)}"
    }
}

data class RecipePreview(
    val id: String,
    @param:StringRes val titleRes: Int,
    @param:StringRes val descriptionRes: Int,
    val category: RecipeCategory,
    val prepMinutes: Int,
    val caloriesPerServing: Int,
    val defaultServings: Int,
    val accentColor: Color,
    val emoji: String,
    val ingredients: List<IngredientItem>
)

data class ShoppingItem(
    val id: Long,
    val name: String,
    val isChecked: Boolean = false
)
