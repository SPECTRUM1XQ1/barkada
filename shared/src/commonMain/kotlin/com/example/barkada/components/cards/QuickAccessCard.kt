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
fun QuickAccessCard(title: String, subTitle: String, modifier: Modifier = Modifier,
                    icon: DrawableResource = Res.drawable.ic_paw_print,
                    tint: Color = Color(0xFFEAF0D6), onCLick: () -> Unit) {
    BarkCard(modifier) {
        Column(Modifier.fillMaxWidth().clickable(onClick = onCLick).padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            IconBox(icon, color = tint)
            Text(title, fontWeight = FontWeight.Bold)
            Text(subTitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
