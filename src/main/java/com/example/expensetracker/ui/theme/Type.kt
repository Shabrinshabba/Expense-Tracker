package com.example.expensetracker.ui.theme

import androidx.compose.material3.Typography // FIX: Unresolved reference 'Typography'
import androidx.compose.ui.text.TextStyle // FIX: Unresolved reference 'compose' and 'TextStyle'
import androidx.compose.ui.text.font.FontFamily // FIX: Unresolved reference 'FontFamily'
import androidx.compose.ui.text.font.FontWeight // FIX: Unresolved reference 'FontWeight'
import androidx.compose.ui.unit.sp // FIX: Unresolved reference 'sp'

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)