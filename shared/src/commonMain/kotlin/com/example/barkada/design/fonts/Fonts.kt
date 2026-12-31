package com.example.barkada.design.fonts

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import barkada.shared.generated.resources.Res
import barkada.shared.generated.resources.manrope_variablefont_wght
import barkada.shared.generated.resources.dmsans_variablefont_opsz_wght
import org.jetbrains.compose.resources.Font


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

