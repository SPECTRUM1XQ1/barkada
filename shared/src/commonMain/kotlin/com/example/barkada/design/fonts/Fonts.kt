package com.example.barkada.design.fonts

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import barkada.shared.generated.resources.Res
import barkada.shared.generated.resources.manrope_variablefont_wght
import barkada.shared.generated.resources.dmsans_variablefont_opsz_wght
import org.jetbrains.compose.resources.Font
import androidx.compose.material3.Typography
import androidx.compose.ui.unit.dp

@Composable
fun manropeFontFamily(): FontFamily = FontFamily(
    Font(Res.font.manrope_variablefont_wght, FontWeight.ExtraLight),
    Font(Res.font.manrope_variablefont_wght, FontWeight.Light),
    Font(Res.font.manrope_variablefont_wght, FontWeight.Medium),
    Font(Res.font.manrope_variablefont_wght, FontWeight.Normal),
    Font(Res.font.manrope_variablefont_wght, FontWeight.SemiBold),
    Font(Res.font.manrope_variablefont_wght, FontWeight.ExtraBold),
    Font(Res.font.manrope_variablefont_wght, FontWeight.Bold),
)
@Composable
fun dmScansFontFamily(): FontFamily = FontFamily(
    Font(Res.font.dmsans_variablefont_opsz_wght, FontWeight.ExtraLight),
    Font(Res.font.dmsans_variablefont_opsz_wght, FontWeight.Light),
    Font(Res.font.dmsans_variablefont_opsz_wght, FontWeight.Medium),
    Font(Res.font.dmsans_variablefont_opsz_wght, FontWeight.Normal),
    Font(Res.font.dmsans_variablefont_opsz_wght, FontWeight.SemiBold),
    Font(Res.font.dmsans_variablefont_opsz_wght, FontWeight.ExtraBold),
    Font(Res.font.dmsans_variablefont_opsz_wght, FontWeight.Bold),
)

@Composable
fun barkTypography(): Typography {
    val heading = manropeFontFamily()
    val body = dmScansFontFamily()
    val base = Typography()

    return base.copy(
        // Manrope, 800
        headlineLarge = base.headlineLarge.copy(fontFamily = heading, fontWeight = FontWeight.ExtraBold, fontSize = 34.sp, lineHeight = 38.sp, letterSpacing = (-1).sp),   // Hero headline
        headlineSmall = base.headlineSmall.copy(fontFamily = heading, fontWeight = FontWeight.ExtraBold, fontSize = 26.sp),   // App title
        headlineMedium = base.headlineMedium.copy(fontFamily = heading, fontWeight = FontWeight.ExtraBold, fontSize = 30.sp, lineHeight = 36.sp, letterSpacing = (-1).sp),    //Screen Headline
        titleLarge = base.titleLarge.copy(fontFamily = heading, fontWeight = FontWeight.ExtraBold, fontSize = 21.sp, letterSpacing = (-0.5).sp),         // Page and icon header
        titleMedium = base.titleMedium.copy(fontFamily = heading, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp),       // Pet names

        // DM Sans
        bodyLarge = base.bodyLarge.copy(fontFamily = body, fontSize = 14.sp, letterSpacing = 0.sp),     // plain Text
        bodyMedium = base.bodyMedium.copy(fontFamily = body, fontSize = 14.sp, letterSpacing = 0.sp),   // posts
        labelLarge = base.labelLarge.copy(fontFamily = body, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.sp),   // buttons
        bodySmall = base.bodySmall.copy(fontFamily = body, fontSize = 12.sp),     // breed, animal type
        labelSmall = base.labelSmall.copy(fontFamily = body, fontSize = 12.sp, fontWeight = FontWeight.Bold)    // badge
    )
}