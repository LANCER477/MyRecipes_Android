package dev.project.myrecipes.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = TerracottaPrimaryDark,
    onPrimary = OnTerracottaPrimaryDark,
    primaryContainer = TerracottaContainerDark,
    onPrimaryContainer = OnTerracottaContainerDark,
    secondary = BasilSecondaryDark,
    onSecondary = OnBasilSecondaryDark,
    secondaryContainer = BasilContainerDark,
    onSecondaryContainer = OnBasilSecondaryContainerDark,
    tertiary = SaffronTertiaryDark,
    onTertiary = OnSaffronTertiaryDark,
    tertiaryContainer = SaffronContainerDark,
    onTertiaryContainer = OnSaffronContainerDark,
    background = WarmBackgroundDark,
    onBackground = OnWarmDark,
    surface = WarmSurfaceDark,
    onSurface = OnWarmDark,
    surfaceVariant = WarmSurfaceVariantDark,
    onSurfaceVariant = OnWarmVariantDark,
    outline = WarmOutlineDark
)

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = OnTerracottaPrimary,
    primaryContainer = TerracottaContainer,
    onPrimaryContainer = OnTerracottaContainer,
    secondary = BasilSecondary,
    onSecondary = OnBasilSecondary,
    secondaryContainer = BasilContainer,
    onSecondaryContainer = OnBasilSecondaryContainer,
    tertiary = SaffronTertiary,
    onTertiary = OnSaffronTertiary,
    tertiaryContainer = SaffronContainer,
    onTertiaryContainer = OnSaffronContainer,
    background = WarmBackgroundLight,
    onBackground = OnWarmLight,
    surface = WarmSurfaceLight,
    onSurface = OnWarmLight,
    surfaceVariant = WarmSurfaceVariantLight,
    onSurfaceVariant = OnWarmVariantLight,
    outline = WarmOutlineLight
)

@Composable
fun MyRecipesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val insetsController = WindowCompat.getInsetsController(window, view)
                insetsController.isAppearanceLightStatusBars = !darkTheme
                insetsController.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
