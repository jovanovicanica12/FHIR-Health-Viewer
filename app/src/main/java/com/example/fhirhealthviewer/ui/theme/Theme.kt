package com.example.fhirhealthviewer.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = OrangeColor,
    onPrimary = WhiteColor,

    secondary = OrangeColor,
    onSecondary = WhiteColor,

    background = BlackColor,
    onBackground = WhiteColor,

    surface = GrayColor,
    onSurface = WhiteColor,

    tertiary = OrangeColor,
    onTertiary = WhiteColor
)

private val LightColorScheme = lightColorScheme(
    primary = OrangeColor,
    onPrimary = WhiteColor,

    secondary = OrangeColor,
    onSecondary = WhiteColor,

    background = WhiteColor,
    onBackground = BlackColor,

    surface = WhiteColor,
    onSurface = BlackColor,

    tertiary = OrangeColor,
    onTertiary = WhiteColor
)

@Composable
fun FHIRHealthViewerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}