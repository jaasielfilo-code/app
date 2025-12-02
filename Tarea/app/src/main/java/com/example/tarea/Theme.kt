package com.example.tarea

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// 1. Paleta de colores personalizada inspirada en Italia
val VerdeBandera = Color(0xFF009246)
val BlancoHueso = Color(0xFFF4F3F0)
val RojoVino = Color(0xFFCE2B37)
val GrisOscuroTexto = Color(0xFF333333)
val GrisClaroFondo = Color(0xFFE8E8E8)

private val LightColorScheme = lightColorScheme(
    primary = VerdeBandera,
    secondary = RojoVino,
    background = BlancoHueso,
    surface = BlancoHueso,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = GrisOscuroTexto,
    onSurface = GrisOscuroTexto
)

// 2. Tipografía personalizada
val AppTypography = Typography(
    headlineLarge = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 30.sp),
    headlineMedium = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.SemiBold, fontSize = 24.sp),
    titleLarge = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Bold, fontSize = 22.sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal, fontSize = 14.sp)
)

// 3. Tema principal de la aplicación
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = AppTypography,
        content = content
    )
}
