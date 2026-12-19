package com.example.foodapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.foodapp.R

val Green = Color(0xFF007F6A)
val PageColor = Color(0xFFFAFAFA)
val TextColor = Color(0xFF262628)
val GrayText = Color(0xFF898989)
val Sansation = FontFamily(
    Font(R.font.sansation_regular, FontWeight.Normal),
    Font(R.font.sansation_bold, FontWeight.Bold)
)

@Composable
fun FoodAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Green,
            onPrimary = Color.White,
            background = PageColor,
            surface = Color.White,
            onSurface = TextColor
        ),
        content = content
    )
}

