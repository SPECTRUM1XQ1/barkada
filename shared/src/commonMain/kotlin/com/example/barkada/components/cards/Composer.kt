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
import com.example.barkada.components.dialog.CreatePostDialog
import com.example.barkada.components.header.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.navigation.*
import com.example.barkada.design.fonts.*
import com.example.barkada.screens.*

@Composable
fun PostComposer() {
    var text by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    val color = MaterialTheme.colorScheme
    BarkCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Avatar("P")
                Spacer(Modifier.width(12.dp))
                TextField(text, { text = it }, Modifier.weight(1f),
                    placeholder = { Text("Share something with the pack...", maxLines = 1) },
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = color.background, unfocusedContainerColor = color.background,
                        focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent))
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = {}, colors = ButtonDefaults.textButtonColors(contentColor = color.tertiary)) {
                    Icon(painterResource(Res.drawable.ic_image), null, Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Photo")
                }
                Spacer(Modifier.weight(1f))
                CustomizeButton("Create Post", onClick = {showDialog = true}, icon = AppIcon.plus)
                CreatePostDialog(showDialog = showDialog, onClosed = {showDialog = false})
            }
        }
    }
}

@Composable
fun Avatar(initials: String) {
    Box(Modifier.size(44.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape), contentAlignment = Alignment.Center) {
        Text(initials, color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
    }
}
