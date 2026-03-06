package com.alpha900i.a9ikiching.ui.theme

import androidx.compose.ui.graphics.Color

data class BaseColors(
    val textColor: Color,
    val backgroundColor: Color,
    val blueFF: Color,
    val blue88: Color,
    val orange: Color,
    val silver: Color
)

data class DerivedColors(
    val sectionDivision: Color,
    val iChingBackgroundLine: Color,
    val iChingLine: Color,
    val primaryCoin: Color,
    val secondaryCoin: Color
)

val LightBaseColors = BaseColors(
    textColor = Color(0xFF000000),
    backgroundColor = Color(0xFFFFFFFF),
    blueFF = Color(0xFF0000FF),
    blue88 = Color(0xFF000088),
    orange = Color(0xFFFFA500),
    silver = Color(0xFFC0C0C0)
)
val LightDerivedColors = DerivedColors(
    sectionDivision = LightBaseColors.silver,
    iChingBackgroundLine = LightBaseColors.silver,
    iChingLine = LightBaseColors.textColor,
    primaryCoin = LightBaseColors.blueFF,
    secondaryCoin = LightBaseColors.orange
)

val DarkBaseColors = BaseColors(
    textColor = Color(0xFFFFFFFF),
    backgroundColor = Color(0xFF121212),
    blueFF = Color(0xFF4A6AFF),
    blue88 = Color(0xFF1E40E0),
    orange = Color(0xFFC77200),
    silver = Color(0xFF303030)
)
val DarkDerivedColors = DerivedColors(
    sectionDivision = DarkBaseColors.silver,
    iChingBackgroundLine = DarkBaseColors.silver,
    iChingLine = DarkBaseColors.textColor,
    primaryCoin = DarkBaseColors.blueFF,
    secondaryCoin = DarkBaseColors.orange
)