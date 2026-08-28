package com.example.portalrm.ui.theme

import android.app.Activity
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

private val DarkColorScheme = darkColorScheme(
    primary = PortalGreen,
    secondary = RickBlue,
    tertiary = MortyYellow,
    background = SpaceBlack,
    surface = DarkGrey,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
    outline = ToxicGreen
)

private val LightColorScheme = lightColorScheme(
    primary = PortalGreen,
    secondary = RickBlue,
    tertiary = MortyYellow,
    background = LightGrey,
    surface = Color.White,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = SpaceBlack,
    onSurface = SpaceBlack,
    outline = PortalGreen
)

@Composable
fun PortalrmTheme(
    darkTheme: Boolean = true, // Force dark theme for Rick and Morty look
    dynamicColor: Boolean = false, // Disable dynamic color to maintain branding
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
