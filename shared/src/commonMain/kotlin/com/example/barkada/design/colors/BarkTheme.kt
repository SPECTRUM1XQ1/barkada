package com.example.barkada.design.colors

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.barkada.design.fonts.barkTypography

private val Primary = Color(0xFF91AA4F)
private val DarkGreen = Color(0xFF3D5420)
private val Background = Color(0xFFFAFAF5)
private val Surface = Color(0xFFFFFFFF)
private val TextMain = Color(0xFF202617)
private val TextSecondary = Color(0xFF59604E)
private val Border = Color(0xFFE7E9DF)
private val LightGreen = Color(0xFFEAF0D6)
private val Danger = Color(0xFF9B3228)
private val SelectedTab = Color(0xFFE9EFD7)   // add these two with your other vals
private val PaleGreen = Color(0xFFE6EBD4)

private val BarkColors = lightColorScheme(
    primary = Primary,                    // green button
    onPrimary = TextMain,                 // text on the button
    primaryContainer = PaleGreen,
    onPrimaryContainer = TextMain,
    tertiary = DarkGreen,                 // green text
    background = Background,              // page
    onBackground = TextMain,
    surface = Surface,                    // header
    onSurface = TextMain,                 // main text
    onSurfaceVariant = TextSecondary,     // gray text
    surfaceContainer = Surface,           // bottom bar
    surfaceContainerHighest = Surface,    // cards
    secondaryContainer = SelectedTab,     // selected tab
    outline = Border,
    outlineVariant = Border,
    error = Danger,                       // Delete, Logout
)
@Composable
fun BarkTheme(content: @Composable ()-> Unit){
    MaterialTheme(colorScheme = BarkColors, typography = barkTypography(), content = content)
}