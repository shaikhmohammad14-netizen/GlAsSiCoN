package com.glassicon.pack.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.glassicon.pack.model.ThemeMode

@Immutable
data class GlassPalette(
    val mode: ThemeMode,
    val isDark: Boolean,
    val bgTop: Color,
    val bgBottom: Color,
    val cardFill: Color,
    val cardBorder: Color,
    val cardHighlight: Color,
    val navFill: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val accentSoft: Color,
    val accentAlt: Color,
    val chipSelected: Color,
    val chipSelectedText: Color,
    val chipUnselected: Color
)

val LocalGlassPalette = staticCompositionLocalOf {
    lightGlassPalette(ThemeMode.LIGHT)
}

fun lightGlassPalette(mode: ThemeMode) = GlassPalette(
    mode = mode,
    isDark = false,
    bgTop = if (mode == ThemeMode.AMBIENT) Color(0xFFECE6FF) else Color(0xFFF6F7FC),
    bgBottom = if (mode == ThemeMode.AMBIENT) Color(0xFFD9EEFF) else Color(0xFFEAEFF9),
    cardFill = if (mode == ThemeMode.AMBIENT) Color(0x9EFFFFFF) else Color(0xB8FFFFFF),
    cardBorder = Color(0xE6FFFFFF),
    cardHighlight = Color(0x66FFFFFF),
    navFill = Color(0xD8FFFFFF),
    textPrimary = Color(0xFF1E2438),
    textSecondary = Color(0xFF5F6A85),
    accent = Color(0xFF5A67F2),
    accentSoft = Color(0x245A67F2),
    accentAlt = Color(0xFFE86CA8),
    chipSelected = Color(0xFF232942),
    chipSelectedText = Color(0xFFFFFFFF),
    chipUnselected = Color(0x8FFFFFFF)
)

fun darkGlassPalette() = GlassPalette(
    mode = ThemeMode.DARK,
    isDark = true,
    bgTop = Color(0xFF0E1017),
    bgBottom = Color(0xFF151926),
    cardFill = Color(0x5221273A),
    cardBorder = Color(0x3DFFFFFF),
    cardHighlight = Color(0x18FFFFFF),
    navFill = Color(0xCC161A28),
    textPrimary = Color(0xFFF1F4FC),
    textSecondary = Color(0xFF9BA6C4),
    accent = Color(0xFF7D9BFF),
    accentSoft = Color(0x337D9BFF),
    accentAlt = Color(0xFFF07BB6),
    chipSelected = Color(0xFFEDF1FF),
    chipSelectedText = Color(0xFF131726),
    chipUnselected = Color(0x33FFFFFF)
)

private val GlassTypography = Typography(
    displaySmall = TextStyle(
        fontSize = 30.sp,
        lineHeight = 36.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.5).sp
    ),
    headlineSmall = TextStyle(
        fontSize = 22.sp,
        lineHeight = 28.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = (-0.3).sp
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal
    ),
    bodySmall = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Normal
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun GlAsSiCoNTheme(
    mode: ThemeMode,
    content: @Composable () -> Unit
) {
    val palette = when (mode) {
        ThemeMode.LIGHT -> lightGlassPalette(ThemeMode.LIGHT)
        ThemeMode.AMBIENT -> lightGlassPalette(ThemeMode.AMBIENT)
        ThemeMode.DARK -> darkGlassPalette()
    }
    val scheme = if (palette.isDark) {
        darkColorScheme(
            primary = palette.accent,
            secondary = palette.accentAlt,
            background = palette.bgTop,
            surface = Color(0xFF161A26),
            onPrimary = Color.White,
            onBackground = palette.textPrimary,
            onSurface = palette.textPrimary
        )
    } else {
        lightColorScheme(
            primary = palette.accent,
            secondary = palette.accentAlt,
            background = palette.bgTop,
            surface = Color.White,
            onPrimary = Color.White,
            onBackground = palette.textPrimary,
            onSurface = palette.textPrimary
        )
    }
    CompositionLocalProvider(LocalGlassPalette provides palette) {
        MaterialTheme(
            colorScheme = scheme,
            typography = GlassTypography,
            content = content
        )
    }
}
