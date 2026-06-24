package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = CalmBlue,
    onPrimary = Color.White,
    primaryContainer = CalmBlueLight,
    onPrimaryContainer = DarkCharcoal,
    secondary = CalmSage,
    onSecondary = Color.White,
    background = SoftCream,
    onBackground = DarkCharcoal,
    surface = Color.White,
    onSurface = DarkCharcoal,
    surfaceVariant = SoftCreamDark,
    onSurfaceVariant = DarkCharcoal,
    error = CoralAlert,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = SoftLavendar,
    onPrimary = DeepCharcoal,
    primaryContainer = SlateBlueMedium,
    onPrimaryContainer = OffWhite,
    secondary = CalmSage,
    onSecondary = Color.White,
    background = DeepCharcoal,
    onBackground = OffWhite,
    surface = SlateBlueDark,
    onSurface = OffWhite,
    surfaceVariant = SlateBlueMedium,
    onSurfaceVariant = OffWhite,
    error = CoralAlert,
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set false to prioritize our beautiful therapeutic color scheme
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
