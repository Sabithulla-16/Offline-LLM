package com.example.llama.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBackgroundAmoled = Color(0xFF050816)
private val DarkCardBackground = Color(0xFF111827)
private val AccentPurple = Color(0xFF9B5CFF)
private val AccentNeon = Color(0xFFB57CFF)
val SuccessColor = Color(0xFF4ADE80)
val DangerColor = Color(0xFFEF4444)

val BackgroundAmoled: Color
    @Composable get() = MaterialTheme.colorScheme.background

val CardBackground: Color
    @Composable get() = MaterialTheme.colorScheme.surface

val PurpleAccent: Color
    @Composable get() = MaterialTheme.colorScheme.primary

val NeonGlow: Color
    @Composable get() = MaterialTheme.colorScheme.secondary

val TextPrimary: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface

val TextSecondary: Color
    @Composable get() = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f)

private val LlamaColors = darkColorScheme(
    background = DarkBackgroundAmoled,
    surface = DarkCardBackground,
    primary = AccentPurple,
    secondary = AccentNeon,
    onBackground = Color.White,
    onSurface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    error = DangerColor,
)

private val LlamaLightColors = lightColorScheme(
    background = Color(0xFFF7F7FC),
    surface = Color(0xFFFFFFFF),
    primary = AccentPurple,
    secondary = Color(0xFF9F7CFF),
    onBackground = Color(0xFF111827),
    onSurface = Color(0xFF111827),
    onPrimary = Color.White,
    onSecondary = Color.White,
    error = DangerColor,
)

private val LlamaTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 38.sp,
        lineHeight = 42.sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
    ),
)

private val LlamaShapes = Shapes(
    extraSmall = androidx.compose.foundation.shape.RoundedCornerShape(10.dp),
    small = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(18.dp),
    large = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
    extraLarge = androidx.compose.foundation.shape.RoundedCornerShape(30.dp),
)

@Composable
fun LlamaTheme(
    darkMode: Boolean = true,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkMode) LlamaColors else LlamaLightColors,
        typography = LlamaTypography,
        shapes = LlamaShapes,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = if (darkMode) {
                            listOf(
                                Color(0xFF040612),
                                DarkBackgroundAmoled,
                                Color(0xFF050A1D),
                            )
                        } else {
                            listOf(
                                Color(0xFFF9FAFF),
                                Color(0xFFF3F1FF),
                                Color(0xFFEDEBFF),
                            )
                        }
                    )
                )
        ) {
            content()
        }
    }
}
