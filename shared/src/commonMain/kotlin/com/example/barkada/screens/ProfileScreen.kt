package com.example.barkada.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.header.PageHeader
import com.example.barkada.components.buttons.ProfileButton

@Composable
fun ProfileScreen(onNavigate: (String) -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PageHeader("ACCOUNT", "My Profile", "Manage your BARKada account and membership.")

        Card(Modifier.fillMaxWidth()) {
            Column(
                Modifier.fillMaxWidth().padding(20.dp),        // so centering works
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(Modifier.size(64.dp).background(Color.LightGray, shape = RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                    Text("PL") }
                Text("Pet Lover", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("petlover@example.com")
                Text("Basic member", fontSize = 12.sp)
                OutlinedButton(onClick = {}) { Text("Edit Profile") }
            }
        }

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(14.dp)) {
                ProfileButton("My Pets ›",       Modifier.fillMaxWidth()) { onNavigate("My Pets") }
                ProfileButton("My Pets ›",       Modifier.fillMaxWidth()) { onNavigate("My Pets")}
                ProfileButton("My Posts ›",      Modifier.fillMaxWidth()) {onNavigate("My Pets")}
                ProfileButton("Settings",        Modifier.fillMaxWidth()) {onNavigate("Setting")}
                ProfileButton("BARKada Premium", Modifier.fillMaxWidth()) {onNavigate("BARKada Premium")
            }
        }
        ProfileButton("Logout", color = Color.Red) {onNavigate("Logout")}
        }
    }
}
