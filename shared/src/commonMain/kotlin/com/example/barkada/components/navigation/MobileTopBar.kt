package com.example.barkada.components.navigation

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
fun MobileTopBar(onNavigate: (String) -> Unit) {
    val color = MaterialTheme.colorScheme
    Column(Modifier.background(color.surface).statusBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(Res.drawable.logo), "BARKada logo", Modifier.size(48.dp).clickable { onNavigate("Home") })
            Spacer(Modifier.width(12.dp))
            Text(buildAnnotatedString {
                append("BARK")
                withStyle(SpanStyle(color = Color(0xFF5A7830))) { append("ada") }
            }, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.weight(1f))
            Box(Modifier.size(48.dp).border(1.dp, color.outline, CircleShape), contentAlignment = Alignment.Center) {
                CustomizeIconButton(AppIcon.notification, "Notifications") {}
            }
            Spacer(Modifier.width(12.dp))
            Box(Modifier.size(44.dp).clip(CircleShape).background(color.primaryContainer).clickable { onNavigate("Profile") },
                contentAlignment = Alignment.Center) {
                Text("P", color = color.tertiary, fontWeight = FontWeight.Bold)
            }
        }
        HorizontalDivider(color = color.outline)
    }
}

@Composable
fun BottomBar(screen: String, onNavigate: (String) -> Unit) {
    val color = MaterialTheme.colorScheme
    val items = listOf("Home" to AppIcon.homeIcon, "My Pets" to AppIcon.paw, "Lost & Found" to AppIcon.pin,
        "Adoption" to AppIcon.heart, "Profile" to AppIcon.user)
    Column(Modifier.background(color.surface).navigationBarsPadding()) {
        HorizontalDivider(color = color.outline)
        Row(Modifier.fillMaxWidth().height(72.dp).padding(horizontal = 4.dp)) {
            items.forEach { (name, icon) ->
                val selected = screen == name
                val tint = if (selected) color.tertiary else color.onSurfaceVariant
                Column(
                    Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(14.dp))
                        .background(if (selected) color.secondaryContainer else Color.Transparent)
                        .clickable { onNavigate(name) },
                    horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
                ) {
                    Icon(painterResource(icon), null, Modifier.size(22.dp), tint = tint)
                    Text(name, color = tint, style = MaterialTheme.typography.labelSmall, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                }
            }
        }
    }
}
