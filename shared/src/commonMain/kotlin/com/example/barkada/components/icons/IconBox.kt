package com.example.barkada.components.icons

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
fun IconBox(icon: DrawableResource, size: Dp = 40.dp, color: Color = Color(0xFFEAF0D6)) {
    Box(Modifier.size(size).background(color, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
        Icon(painterResource(icon), null, Modifier.size(size / 2), tint = MaterialTheme.colorScheme.tertiary)
    }
}

@Composable
fun Badge(text: String, background: Color = Color(0xFFEAF0D6), color: Color = MaterialTheme.colorScheme.tertiary) {
    Text(text, Modifier.background(background, CircleShape).padding(horizontal = 10.dp, vertical = 4.dp),
        color = color, style = MaterialTheme.typography.labelSmall)
}
