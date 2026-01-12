package com.workplacepsychsafetyos.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = SafetyTealDark,
    secondary = SignalSlateDark,
    tertiary = SignalSlateDark,
    background = MistSurfaceDark,
    surface = MistSurfaceDark,
)

private val LightColorScheme = lightColorScheme(
    primary = SafetyTeal,
    secondary = SignalSlate,
    tertiary = SignalSlate,
    background = MistSurface,
    surface = MistSurface,
    onBackground = Ink,
    onSurface = Ink,
)

@Composable
fun WorkplacePsychSafetyOSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
