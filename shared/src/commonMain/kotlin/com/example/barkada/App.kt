package com.example.barkada

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.barkada.components.icons.AppIcon
import com.example.barkada.components.navigation.BottomBar
import com.example.barkada.components.navigation.MobileTopBar
import com.example.barkada.components.navigation.SideBAr
import com.example.barkada.components.navigation.TopBar
import com.example.barkada.screens.*
import com.example.barkada.design.colors.BarkTheme
import org.jetbrains.compose.resources.painterResource
@Composable
@Preview
fun App() {
    var screen by remember { mutableStateOf("Home") }
    BarkTheme {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            if (maxWidth < 600.dp) {
                Scaffold(
                    topBar = { MobileTopBar { screen = it } },
                    bottomBar = { BottomBar(screen) { screen = it } }
                ) { padding ->
                    Column(Modifier.padding(padding)) {
                        ScreenContent(screen) { screen = it }
                    }
                }
            } else {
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
        }
    }
}