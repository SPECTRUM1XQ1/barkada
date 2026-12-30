package com.example.barkada.screens

import androidx.compose.runtime.Composable

@Composable
fun ScreenContent(screen: String, onNavigate: (String) -> Unit) {
    when (screen) {
        "Home" -> HomeScreen()
        "Profile" -> ProfileScreen(onNavigate = onNavigate)
        "My Pets" -> MyPetsScreen()
        "Lost & Found" -> LostFoundScreen()
        "Adoption" -> AdoptionScreen()
    }
}