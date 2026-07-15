package com.example.shmr.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.compositionLocalOf


@Stable
class NavColors(
    val backgroundColor: Color,
    val indicatorColor: Color,
    val selectedColor: Color,
    val unselectedColor: Color
)

val LightNavColors = NavColors(
    backgroundColor = Color(0xFFF3EDF7),
    indicatorColor = Color(0xFFE8DEF8),
    selectedColor = Color(0xFF1D1B20),
    unselectedColor = Color(0xFF49454F)
)

val DarkNavColors = NavColors(
    backgroundColor = Color(0xFF1C1B1F),
    indicatorColor = Color(0xFF4A4458),
    selectedColor = Color(0xFFE6E1E5),
    unselectedColor = Color(0xFFCAC4D0)
)

val LocalNavColors = compositionLocalOf { LightNavColors }

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40



    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun ShmrTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val navColors = if (darkTheme) DarkNavColors else LightNavColors
    CompositionLocalProvider(LocalNavColors provides navColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}