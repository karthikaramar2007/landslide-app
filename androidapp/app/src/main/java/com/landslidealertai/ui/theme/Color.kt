package com.landslidealertai.ui.theme

import androidx.compose.ui.graphics.Color

val ForestGreen = Color(0xFF228B22)
val PrimaryHover = Color(0xFF196619)
val SecondaryMint = Color(0xFF3EB489)
val MintAccent = Color(0xFFE8F5E9)

val AppBackground = Color(0xFFF9F9FC)
val AppSurface = Color(0xFFFFFFFF)
val PrimaryText = Color(0xFF1A1C1E)
val SecondaryText = Color(0xFF5F6368)
val TextMuted = Color(0xFF9E9E9E)

val SuccessGreen = Color(0xFF2E7D32)
val RiskCritical = Color(0xFFD32F2F) // red (80..100)
val RiskHigh = Color(0xFFF57C00)     // orange (60..79)
val RiskModerate = Color(0xFFF9A825) // yellow (40..59)
val RiskLow = Color(0xFF228B22)      // green (<40)

val BorderLight = Color(0xFFE2E2E5)
val OutlineGrey = Color(0xFF6F7A6A)
val SurfaceContainerLow = Color(0xFFF8F9FA)

fun riskColor(score: Int): Color = when (score) {
    in 80..100 -> RiskCritical // red
    in 60..79  -> RiskHigh     // orange
    in 40..59  -> RiskModerate // yellow
    else       -> RiskLow      // green
}

