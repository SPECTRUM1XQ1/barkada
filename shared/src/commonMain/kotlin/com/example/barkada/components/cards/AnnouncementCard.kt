package com.example.barkada.components.cards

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
fun Announcement(tags: String, title: String, message: String) {
    BarkCard(Modifier.fillMaxWidth(), containerColor = Color(0xFFF2F6E1)) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Badge(tags)
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(message, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
