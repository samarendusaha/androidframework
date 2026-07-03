package sam.dev.framework.ui.theme.basic

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import sam.dev.framework.ui.theme.AppShapes
import sam.dev.framework.ui.theme.AppTypography
import sam.dev.framework.ui.theme.AppThemeType
import sam.dev.framework.ui.theme.ThemeMode
import sam.dev.framework.ui.theme.ContrastLevel
import sam.dev.framework.ui.theme.AppWidgetConfig
import sam.dev.framework.ui.theme.LocalAppWidgetConfig
import androidx.compose.runtime.CompositionLocalProvider

// Blue
import sam.dev.framework.ui.theme.blue.BlueLightScheme
import sam.dev.framework.ui.theme.blue.BlueDarkScheme
import sam.dev.framework.ui.theme.blue.BlueLightMediumContrastScheme
import sam.dev.framework.ui.theme.blue.BlueDarkMediumContrastScheme
import sam.dev.framework.ui.theme.blue.BlueLightHighContrastScheme
import sam.dev.framework.ui.theme.blue.BlueDarkHighContrastScheme

// Red
import sam.dev.framework.ui.theme.red.RedLightScheme
import sam.dev.framework.ui.theme.red.RedDarkScheme
import sam.dev.framework.ui.theme.red.RedLightMediumContrastScheme
import sam.dev.framework.ui.theme.red.RedDarkMediumContrastScheme
import sam.dev.framework.ui.theme.red.RedLightHighContrastScheme
import sam.dev.framework.ui.theme.red.RedDarkHighContrastScheme

// Green
import sam.dev.framework.ui.theme.green.GreenLightScheme
import sam.dev.framework.ui.theme.green.GreenDarkScheme
import sam.dev.framework.ui.theme.green.GreenLightMediumContrastScheme
import sam.dev.framework.ui.theme.green.GreenDarkMediumContrastScheme
import sam.dev.framework.ui.theme.green.GreenLightHighContrastScheme
import sam.dev.framework.ui.theme.green.GreenDarkHighContrastScheme

// Pink
import sam.dev.framework.ui.theme.pink.PinkLightScheme
import sam.dev.framework.ui.theme.pink.PinkDarkScheme
import sam.dev.framework.ui.theme.pink.PinkLightMediumContrastScheme
import sam.dev.framework.ui.theme.pink.PinkDarkMediumContrastScheme
import sam.dev.framework.ui.theme.pink.PinkLightHighContrastScheme
import sam.dev.framework.ui.theme.pink.PinkDarkHighContrastScheme

// Yellow
import sam.dev.framework.ui.theme.yellow.YellowLightScheme
import sam.dev.framework.ui.theme.yellow.YellowDarkScheme
import sam.dev.framework.ui.theme.yellow.YellowLightMediumContrastScheme
import sam.dev.framework.ui.theme.yellow.YellowDarkMediumContrastScheme
import sam.dev.framework.ui.theme.yellow.YellowLightHighContrastScheme
import sam.dev.framework.ui.theme.yellow.YellowDarkHighContrastScheme

// Purple
import sam.dev.framework.ui.theme.purple.PurpleLightScheme
import sam.dev.framework.ui.theme.purple.PurpleDarkScheme
import sam.dev.framework.ui.theme.purple.PurpleLightMediumContrastScheme
import sam.dev.framework.ui.theme.purple.PurpleDarkMediumContrastScheme
import sam.dev.framework.ui.theme.purple.PurpleLightHighContrastScheme
import sam.dev.framework.ui.theme.purple.PurpleDarkHighContrastScheme

// Orange
import sam.dev.framework.ui.theme.orange.OrangeLightScheme
import sam.dev.framework.ui.theme.orange.OrangeDarkScheme
import sam.dev.framework.ui.theme.orange.OrangeLightMediumContrastScheme
import sam.dev.framework.ui.theme.orange.OrangeDarkMediumContrastScheme
import sam.dev.framework.ui.theme.orange.OrangeLightHighContrastScheme
import sam.dev.framework.ui.theme.orange.OrangeDarkHighContrastScheme

private val LightColors = lightColorScheme(
    primary = md_theme_light_primary,
    onPrimary = md_theme_light_onPrimary,
    primaryContainer = md_theme_light_primaryContainer,
    onPrimaryContainer = md_theme_light_onPrimaryContainer,
    secondary = md_theme_light_secondary,
    onSecondary = md_theme_light_onSecondary,
    secondaryContainer = md_theme_light_secondaryContainer,
    onSecondaryContainer = md_theme_light_onSecondaryContainer,
    tertiary = md_theme_light_tertiary,
    onTertiary = md_theme_light_onTertiary,
    tertiaryContainer = md_theme_light_tertiaryContainer,
    onTertiaryContainer = md_theme_light_onTertiaryContainer,
    background = md_theme_light_background,
    onBackground = md_theme_light_onBackground,
    surface = md_theme_light_surface,
    onSurface = md_theme_light_onSurface,
    surfaceVariant = md_theme_light_surfaceVariant,
    onSurfaceVariant = md_theme_light_onSurfaceVariant,
    error = md_theme_light_error,
    onError = md_theme_light_onError,
    errorContainer = md_theme_light_primaryContainer,
    onErrorContainer = md_theme_light_onPrimaryContainer
)

private val DarkColors = darkColorScheme(
    primary = md_theme_dark_primary,
    onPrimary = md_theme_dark_onPrimary,
    primaryContainer = md_theme_dark_primaryContainer,
    onPrimaryContainer = md_theme_dark_onPrimaryContainer,
    secondary = md_theme_dark_secondary,
    onSecondary = md_theme_dark_onSecondary,
    secondaryContainer = md_theme_dark_secondaryContainer,
    onSecondaryContainer = md_theme_dark_onSecondaryContainer,
    tertiary = md_theme_dark_tertiary,
    onTertiary = md_theme_dark_onTertiary,
    tertiaryContainer = md_theme_dark_tertiaryContainer,
    onTertiaryContainer = md_theme_dark_onTertiaryContainer,
    background = md_theme_dark_background,
    onBackground = md_theme_dark_onBackground,
    surface = md_theme_dark_surface,
    onSurface = md_theme_dark_onSurface,
    surfaceVariant = md_theme_dark_surfaceVariant,
    onSurfaceVariant = md_theme_dark_onSurfaceVariant,
    error = md_theme_dark_error,
    onError = md_theme_dark_onError
)

private fun getThemeColors(type: AppThemeType, isDark: Boolean, contrast: ContrastLevel): ColorScheme {
    return when (type) {
        AppThemeType.DEFAULT -> if (isDark) DarkColors else LightColors
        AppThemeType.BLUE -> when (contrast) {
            ContrastLevel.STANDARD -> if (isDark) BlueDarkScheme else BlueLightScheme
            ContrastLevel.MEDIUM -> if (isDark) BlueDarkMediumContrastScheme else BlueLightMediumContrastScheme
            ContrastLevel.HIGH -> if (isDark) BlueDarkHighContrastScheme else BlueLightHighContrastScheme
        }
        AppThemeType.RED -> when (contrast) {
            ContrastLevel.STANDARD -> if (isDark) RedDarkScheme else RedLightScheme
            ContrastLevel.MEDIUM -> if (isDark) RedDarkMediumContrastScheme else RedLightMediumContrastScheme
            ContrastLevel.HIGH -> if (isDark) RedDarkHighContrastScheme else RedLightHighContrastScheme
        }
        AppThemeType.GREEN -> when (contrast) {
            ContrastLevel.STANDARD -> if (isDark) GreenDarkScheme else GreenLightScheme
            ContrastLevel.MEDIUM -> if (isDark) GreenDarkMediumContrastScheme else GreenLightMediumContrastScheme
            ContrastLevel.HIGH -> if (isDark) GreenDarkHighContrastScheme else GreenLightHighContrastScheme
        }
        AppThemeType.PINK -> when (contrast) {
            ContrastLevel.STANDARD -> if (isDark) PinkDarkScheme else PinkLightScheme
            ContrastLevel.MEDIUM -> if (isDark) PinkDarkMediumContrastScheme else PinkLightMediumContrastScheme
            ContrastLevel.HIGH -> if (isDark) PinkDarkHighContrastScheme else PinkLightHighContrastScheme
        }
        AppThemeType.YELLOW -> when (contrast) {
            ContrastLevel.STANDARD -> if (isDark) YellowDarkScheme else YellowLightScheme
            ContrastLevel.MEDIUM -> if (isDark) YellowDarkMediumContrastScheme else YellowLightMediumContrastScheme
            ContrastLevel.HIGH -> if (isDark) YellowDarkHighContrastScheme else YellowLightHighContrastScheme
        }
        AppThemeType.PURPLE -> when (contrast) {
            ContrastLevel.STANDARD -> if (isDark) PurpleDarkScheme else PurpleLightScheme
            ContrastLevel.MEDIUM -> if (isDark) PurpleDarkMediumContrastScheme else PurpleLightMediumContrastScheme
            ContrastLevel.HIGH -> if (isDark) PurpleDarkHighContrastScheme else PurpleLightHighContrastScheme
        }
        AppThemeType.ORANGE -> when (contrast) {
            ContrastLevel.STANDARD -> if (isDark) OrangeDarkScheme else OrangeLightScheme
            ContrastLevel.MEDIUM -> if (isDark) OrangeDarkMediumContrastScheme else OrangeLightMediumContrastScheme
            ContrastLevel.HIGH -> if (isDark) OrangeDarkHighContrastScheme else OrangeLightHighContrastScheme
        }
    }
}

@Composable
fun FrameworkTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    dynamicColor: Boolean = false,
    themeType: AppThemeType = AppThemeType.DEFAULT,
    contrastLevel: ContrastLevel = ContrastLevel.STANDARD,
    widgetConfig: AppWidgetConfig = AppWidgetConfig(),
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme =
        when {
            dynamicColor &&
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                val context = LocalContext.current
                if (darkTheme)
                    dynamicDarkColorScheme(context)
                else
                    dynamicLightColorScheme(context)
            }
            else -> getThemeColors(themeType, darkTheme, contrastLevel)
        }
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.surface.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
        }
    }
    
    CompositionLocalProvider(LocalAppWidgetConfig provides widgetConfig) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
