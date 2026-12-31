package com.example.barkada.components.header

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
private fun SectionTitle(icon: DrawableResource, title: String, modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(icon), null, Modifier.size(22.dp), tint = MaterialTheme.colorScheme.tertiary)
        Spacer(Modifier.width(10.dp))
        Text(title, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
fun CustomizeSectionHeader(icon: DrawableResource, title: String, action: String, onClick: () -> Unit) {
    FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        SectionTitle(icon, title, Modifier.align(Alignment.CenterVertically))
        TextButton(onClick, colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.tertiary)) {
            Text(action, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun IconHeader(icon: DrawableResource, title: String) {
    SectionTitle(icon, title, Modifier.fillMaxWidth())
}

@Composable
fun Header(title: String) {
    Text(title, style = MaterialTheme.typography.titleLarge)
}

@Composable
fun PageHeader(label: String, title: String, subtitle: String, buttonText: String? = null,
               secondButton: String? = null, onClick: () -> Unit = {}, secondOnClick: () -> Unit = {}) {
    Column(Modifier.fillMaxWidth().padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, color = MaterialTheme.colorScheme.tertiary, style = MaterialTheme.typography.labelSmall, letterSpacing = 2.sp)
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (buttonText != null) CustomizeButton(buttonText, onClick)
            if (secondButton != null) CustomizeOutlineButton(secondButton, secondOnClick)
        }
    }
}
