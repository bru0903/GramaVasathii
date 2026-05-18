package com.gramavasathi.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ─── Grama Vasathi Earthy Colour Palette ─────────────────────────────────────
object GramaColors {
    val Earth         = Color(0xFF7C4A1E)
    val EarthLight    = Color(0xFFA0622D)
    val Clay          = Color(0xFFC8783A)
    val ClayLight     = Color(0xFFE8A96A)
    val Cream         = Color(0xFFFDF6EC)
    val WarmWhite     = Color(0xFFFFFBF5)
    val Leaf          = Color(0xFF4A7C3F)
    val LeafLight     = Color(0xFF6BA05A)
    val Sky           = Color(0xFF5B8DB8)
    val Muted         = Color(0xFF8A7060)
    val Border        = Color(0x267C4A1E)

    // Tag colours
    val HygieneGreen  = Color(0xFFE8F5E9)
    val HygieneText   = Color(0xFF2E7D32)
    val ComfortBlue   = Color(0xFFE3F2FD)
    val ComfortText   = Color(0xFF1565C0)
    val SafetyOrange  = Color(0xFFFFF3E0)
    val SafetyText    = Color(0xFFE65100)
    val FoodPink      = Color(0xFFFCE4EC)
    val FoodText      = Color(0xFF880E4F)
}

private val LightColorScheme = lightColorScheme(
    primary          = GramaColors.Earth,
    onPrimary        = GramaColors.Cream,
    primaryContainer = GramaColors.ClayLight,
    secondary        = GramaColors.Leaf,
    onSecondary      = Color.White,
    background       = GramaColors.Cream,
    surface          = GramaColors.WarmWhite,
    onBackground     = GramaColors.Earth,
    onSurface        = GramaColors.Earth,
    outline          = GramaColors.Muted
)

@Composable
fun GramaVasathiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography  = Typography(),
        content     = content
    )
}
