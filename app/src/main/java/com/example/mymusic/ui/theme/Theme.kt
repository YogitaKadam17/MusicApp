package com.example.mymusic.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = NetflixRed,
    onPrimary = NetflixOnDark,
    secondary = NetflixRedDark,
    onSecondary = NetflixOnDark,
    tertiary = NetflixRed,
    background = NetflixBlack,
    onBackground = NetflixOnDark,
    surface = NetflixSurface,
    onSurface = NetflixOnDark,
    surfaceVariant = NetflixSurfaceVariant,
    onSurfaceVariant = NetflixMuted
)

@Composable
fun MyMusicTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}