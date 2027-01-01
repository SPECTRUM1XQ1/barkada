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

object AppIcon {
    val homeIcon = Res.drawable.ic_house
    val notification = Res.drawable.ic_bell
    val paw = Res.drawable.ic_paw_print
    val pin = Res.drawable.ic_map_pin
    val heart = Res.drawable.ic_heart
    val user = Res.drawable.ic_user
    val plus = Res.drawable.ic_plus
    val arrow = Res.drawable.ic_arrow_right
    val close = Res.drawable.ic_x
    @Composable
    fun AppLogo() {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(Res.drawable.logo), "BARKada logo", Modifier.size(40.dp))
            Spacer(Modifier.width(8.dp))
            Text("BARKada", style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Composable
fun StaffLabel() {
    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(AppIcon.homeIcon), null)
        Spacer(Modifier.width(12.dp))
        Text("Staff Workplace")
    }
}
