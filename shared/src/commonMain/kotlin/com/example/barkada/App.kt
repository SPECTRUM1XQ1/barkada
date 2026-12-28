package com.example.barkada

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.barkada.components.navigation.SideBAr
import com.example.barkada.components.navigation.TopBar
import com.example.barkada.screens.*

@Composable
@Preview
fun App() {
    var screen by remember { mutableStateOf(    "Home") }

    Row {
        SideBAr(onNavigate = { screen = it })
        Column {
            TopBar()
            when (screen) {
                "Home" -> HomeScreen()
                "My Pets" -> MyPetsScreen()
                "Pet Care" -> PetCareScreen()
                "Community" -> CommunityScreen()
                "Lost & Lost" -> LostFoundScreen()
                "Adoption" -> AdoptionScreen()
                "Profile" -> ProfileScreen( onNavigate = {})
            }
        }
    }
}