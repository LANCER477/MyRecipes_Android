package dev.project.myrecipes.data.mock

import dev.project.myrecipes.R
import dev.project.myrecipes.model.IngredientItem
import dev.project.myrecipes.model.RecipeCategory
import dev.project.myrecipes.model.RecipePreview
import dev.project.myrecipes.ui.theme.CategoryBreakfastColor
import dev.project.myrecipes.ui.theme.CategoryDessertColor
import dev.project.myrecipes.ui.theme.CategoryMainColor
import dev.project.myrecipes.ui.theme.CategorySoupColor

/**
 * Preview recipes used in Step 1 before connecting TheMealDB REST API in Step 2.
 */
object SampleRecipes {

    val items: List<RecipePreview> = listOf(
        RecipePreview(
            id = "recipe_borscht",
            titleRes = R.string.recipe_1_title,
            descriptionRes = R.string.recipe_1_desc,
            category = RecipeCategory.SOUP,
            prepMinutes = 65,
            caloriesPerServing = 290,
            defaultServings = 4,
            accentColor = CategorySoupColor,
            emoji = "🍲",
            ingredients = listOf(
                IngredientItem("Буряк", "Свёкла", "Beetroot", 300.0, "г", "г", "g"),
                IngredientItem("Картопля", "Картофель", "Potatoes", 400.0, "г", "г", "g"),
                IngredientItem("Капуста білокачанна", "Капуста белокочанная", "White cabbage", 250.0, "г", "г", "g"),
                IngredientItem("Томатна паста", "Томатная паста", "Tomato paste", 2.0, "ст. л.", "ст. л.", "tbsp"),
                IngredientItem("Часник", "Чеснок", "Garlic cloves", 3.0, "зубч.", "зубч.", "pcs")
            )
        ),
        RecipePreview(
            id = "recipe_syrnyky",
            titleRes = R.string.recipe_2_title,
            descriptionRes = R.string.recipe_2_desc,
            category = RecipeCategory.BREAKFAST,
            prepMinutes = 25,
            caloriesPerServing = 340,
            defaultServings = 2,
            accentColor = CategoryBreakfastColor,
            emoji = "🥞",
            ingredients = listOf(
                IngredientItem("Кисломолочний сир 9%", "Творог 9%", "Cottage cheese", 350.0, "г", "г", "g"),
                IngredientItem("Яйце куряче", "Яйцо куриное", "Egg", 1.0, "шт", "шт", "pc"),
                IngredientItem("Борошно", "Мука", "Flour", 50.0, "г", "г", "g"),
                IngredientItem("Цукор ванільний", "Сахар ванильный", "Vanilla sugar", 10.0, "г", "г", "g"),
                IngredientItem("Свіжі ягоди", "Свежие ягоды", "Fresh berries", 80.0, "г", "г", "g")
            )
        ),
        RecipePreview(
            id = "recipe_carbonara",
            titleRes = R.string.recipe_3_title,
            descriptionRes = R.string.recipe_3_desc,
            category = RecipeCategory.MAIN,
            prepMinutes = 20,
            caloriesPerServing = 520,
            defaultServings = 2,
            accentColor = CategoryMainColor,
            emoji = "🍝",
            ingredients = listOf(
                IngredientItem("Спагеті", "Спагетти", "Spaghetti", 220.0, "г", "г", "g"),
                IngredientItem("Бекон / гуанчале", "Бекон / гуанчале", "Bacon / guanciale", 120.0, "г", "г", "g"),
                IngredientItem("Сир Пармезан", "Сыр Пармезан", "Parmesan cheese", 60.0, "г", "г", "g"),
                IngredientItem("Яєчні жовтки", "Яичные желтки", "Egg yolks", 3.0, "шт", "шт", "pcs")
            )
        ),
        RecipePreview(
            id = "recipe_teriyaki",
            titleRes = R.string.recipe_4_title,
            descriptionRes = R.string.recipe_4_desc,
            category = RecipeCategory.MAIN,
            prepMinutes = 30,
            caloriesPerServing = 460,
            defaultServings = 2,
            accentColor = CategoryMainColor,
            emoji = "🍛",
            ingredients = listOf(
                IngredientItem("Куряче філе", "Куриное филе", "Chicken breast", 350.0, "г", "г", "g"),
                IngredientItem("Рис басматі", "Рис басмати", "Basmati rice", 180.0, "г", "г", "g"),
                IngredientItem("Соус теріякі", "Соус терияки", "Teriyaki sauce", 60.0, "мл", "мл", "ml"),
                IngredientItem("Кунжут", "Кунжут", "Sesame seeds", 1.0, "ст. л.", "ст. л.", "tbsp")
            )
        ),
        RecipePreview(
            id = "recipe_fondant",
            titleRes = R.string.recipe_5_title,
            descriptionRes = R.string.recipe_5_desc,
            category = RecipeCategory.DESSERT,
            prepMinutes = 22,
            caloriesPerServing = 410,
            defaultServings = 2,
            accentColor = CategoryDessertColor,
            emoji = "🍫",
            ingredients = listOf(
                IngredientItem("Темний шоколад 70%", "Тёмный шоколад 70%", "Dark chocolate 70%", 100.0, "г", "г", "g"),
                IngredientItem("Вершкове масло", "Сливочное масло", "Butter", 60.0, "г", "г", "g"),
                IngredientItem("Яйця", "Яйца", "Eggs", 2.0, "шт", "шт", "pcs"),
                IngredientItem("Цукрова пудра", "Сахарная пудра", "Powdered sugar", 45.0, "г", "г", "g")
            )
        ),
        RecipePreview(
            id = "recipe_shakshuka",
            titleRes = R.string.recipe_6_title,
            descriptionRes = R.string.recipe_6_desc,
            category = RecipeCategory.BREAKFAST,
            prepMinutes = 18,
            caloriesPerServing = 310,
            defaultServings = 2,
            accentColor = CategoryBreakfastColor,
            emoji = "🍳",
            ingredients = listOf(
                IngredientItem("Томати у власному соку", "Томаты в собственном соку", "Crushed tomatoes", 350.0, "г", "г", "g"),
                IngredientItem("Солодкий перець", "Сладкий перец", "Bell pepper", 1.0, "шт", "шт", "pc"),
                IngredientItem("Яйця", "Яйца", "Eggs", 4.0, "шт", "шт", "pcs"),
                IngredientItem("Сир фета", "Сыр фета", "Feta cheese", 70.0, "г", "г", "g")
            )
        )
    )
}
