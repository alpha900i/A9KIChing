package com.alpha900i.a9ikiching.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = DarkBaseColors.blueFF,
    primaryContainer = DarkBaseColors.blue88,
    onPrimary = DarkBaseColors.black,
    secondary = DarkBaseColors.orange,
    onSecondary = DarkBaseColors.white,
    onSurface = DarkBaseColors.black,
    onSurfaceVariant = DarkBaseColors.blue88,
    background = DarkBaseColors.white

    //        <!-- Status bar with transparency -->
    //        <item name="android:statusBarColor">#801E40E0</item>
)


private val LightColorScheme = lightColorScheme(
    primary = LightBaseColors.blueFF,
    primaryContainer = LightBaseColors.blue88,
    onPrimary = LightBaseColors.white,
    secondary = Teal200,
    secondaryContainer = Teal700,
    onSecondary = LightBaseColors.black,
    onSurface = LightBaseColors.black,
    onSurfaceVariant = LightBaseColors.blue88,
    background = LightBaseColors.white

    //        <!-- Status bar color. -->
    //        <item name="android:statusBarColor">?attr/colorPrimaryVariant</item>
)


val LocalAppColors = staticCompositionLocalOf { LightDerivedColors }
@Composable
fun A9IKIChingTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val (colorScheme, appColors) = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) to DarkDerivedColors
            else dynamicLightColorScheme(context) to LightDerivedColors
        }

        darkTheme -> DarkColorScheme to DarkDerivedColors
        else -> LightColorScheme to LightDerivedColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = {
            CompositionLocalProvider(
                LocalAppColors provides appColors,
                content = content
            )
        }
    )
}