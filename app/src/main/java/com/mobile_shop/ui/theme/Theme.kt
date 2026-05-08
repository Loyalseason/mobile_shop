package com.mobile_shop.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary          = BrandOrange,
    onPrimary        = Color.White,
    primaryContainer = BrandOrangeDim,
    secondary        = Color(0xFFFFB74D),
    background       = SurfaceDark,
    surface          = SurfaceCard,
    onBackground     = OnSurfaceWhite,
    onSurface        = OnSurfaceWhite,
    outline          = Color(0xFF3A3A3A)
)

private val LightColorScheme = lightColorScheme(
    primary          = BrandOrange,
    onPrimary        = Color.White,
    primaryContainer = Color(0xFFFFDDD0),
    secondary        = Color(0xFFE65100),
    background       = Color(0xFFF7F7F7),
    surface          = Color.White,
    onBackground     = Color(0xFF1A1A1A),
    onSurface        = Color(0xFF1A1A1A),
    outline          = Color(0xFFE0E0E0)
)

@Composable
fun MobileShopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography  = AppTypography,
        content     = content
    )
}