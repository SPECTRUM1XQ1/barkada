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
fun PostCard(initials: String, name: String, date: String, caption: String, likes: Int, comments: Int) {
    val color = MaterialTheme.colorScheme
    BarkCard(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Avatar(initials)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold)
                Text(date, color = color.onSurfaceVariant)
            }
            Badge("Sample", Color(0xFFEFF0EA), color.onSurfaceVariant)
        }
        Text(caption, Modifier.padding(start = 16.dp, end = 16.dp, bottom = 12.dp))
        Image(painterResource(Res.drawable.post_dog), "Post photo", Modifier.fillMaxWidth().aspectRatio(1.4f), contentScale = ContentScale.Crop)
        Row(Modifier.padding(horizontal = 4.dp)) {
            listOf(Res.drawable.ic_heart to "$likes", Res.drawable.ic_message_circle to "$comments Comments").forEach { (icon, label) ->
                TextButton(onClick = {}, colors = ButtonDefaults.textButtonColors(contentColor = color.tertiary)) {
                    Icon(painterResource(icon), null, Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(label)
                }
            }
        }
    }
}
