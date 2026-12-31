package com.example.barkada.components.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.buttons.CustomizeIconButton
import com.example.barkada.components.buttons.CustomizeTextButton
import com.example.barkada.components.cards.barkShadow
import com.example.barkada.components.icons.AppIcon
import com.example.barkada.screens.HomeScreen
import com.example.barkada.screens.ProfileScreen
import org.jetbrains.compose.resources.painterResource

@Composable
fun MobileTopBar(onNavigate: (String) -> Unit) {
    Row(
        Modifier.fillMaxWidth().barkShadow()
            .background(MaterialTheme.colorScheme.surface)
            .statusBarsPadding()
            .border(1.dp, MaterialTheme.colorScheme.outline)
            .padding(horizontal = 14.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(onClick = { onNavigate("Home") }){
            Icon(painter = painterResource(AppIcon.notification), "Barkada Logo")
            Spacer(Modifier.width(12.dp))
            Text("BARKada", fontSize = 26.sp, color = Color.Black)
        }
        Spacer(Modifier.weight(1f))        // pushes the rest to the right
        CustomizeIconButton(AppIcon.notification, "Profile") { onNavigate("Profile") }
        Spacer(Modifier.width(12.dp))
        Box(
            Modifier.size(40.dp)
                .background(Color.LightGray, shape = RoundedCornerShape(12.dp))     // the circle shape
                .clickable { onNavigate("Profile") },
            contentAlignment = Alignment.Center
        ) { Text("PL") }
    }
}
@Composable
fun BottomBar(screen: String, onNavigate: (String) -> Unit) {
    val items = listOf(
        "Home" to AppIcon.homeIcon,
        "My Pets" to AppIcon.homeIcon,
        "Lost & Found" to AppIcon.homeIcon,
        "Adoption" to AppIcon.homeIcon,
        "Profile" to AppIcon.homeIcon)
    NavigationBar {
        items.forEach { [name, icon] ->
            NavigationBarItem(
                selected = screen == name,
                onClick = {onNavigate(name) },
                icon = { painterResource(icon) },
                label = { Text(name) }
            )
        }
    }
}