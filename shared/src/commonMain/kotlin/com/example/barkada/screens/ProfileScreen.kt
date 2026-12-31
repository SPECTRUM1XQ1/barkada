package com.example.barkada.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.*
import androidx.compose.foundation.text.input.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.layout.*
import org.jetbrains.compose.resources.*
import barkada.shared.generated.resources.*
import com.example.barkada.components.buttons.*
import com.example.barkada.components.cards.*
import com.example.barkada.components.header.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.navigation.*
import com.example.barkada.design.fonts.*
import com.example.barkada.screens.*

@Composable
fun ProfileScreen(onNavigate: (String) -> Unit) {
    ScreenColumn {
        PageHeader("ACCOUNT", "My Profile", "Manage your BARKada account and membership.")
        BarkCard(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Avatar("P")
                Text("Pet Lover", style = MaterialTheme.typography.titleLarge)
                Text("petlover@example.com", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Badge("Basic member")
                CustomizeOutlineButton("Edit Profile", {})
            }
        }
        BarkCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("My Pets", "My Posts", "Settings", "BARKada Premium").forEach { item ->
                    CustomizeOutlineButton("$item  ›", { if (item == "My Pets") onNavigate(item) }, Modifier.fillMaxWidth())
                }
            }
        }
        ProfileButton("Logout", color = MaterialTheme.colorScheme.error) {}
    }
}
