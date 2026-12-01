package com.example.andro_asas.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PinePrimary,
    onPrimary = CardWarm,
    surface = SurfaceWarm,
    onSurface = InkDark,
    surfaceVariant = CardWarm,
    onSurfaceVariant = InkMuted,
    outline = BorderWarm,
    error = ErrorRed,
    onError = CardWarm
)

@Composable
fun AndroAsasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
