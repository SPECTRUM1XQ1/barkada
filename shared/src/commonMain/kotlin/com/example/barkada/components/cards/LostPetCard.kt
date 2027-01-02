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
import com.example.barkada.components.dialog.ReportDetailsDialog
import com.example.barkada.components.header.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.navigation.*
import com.example.barkada.design.fonts.*
import com.example.barkada.screens.*

@Composable
fun LostPetCard(status: String, name: String, details: String, place: String,
                statusColor: Color = Color(0xFF9B3228), photo: DrawableResource = Res.drawable.milo) {
    val gray = MaterialTheme.colorScheme.onSurfaceVariant
    var showDialog by remember { mutableStateOf(false) }
    var showDialogFound by remember { mutableStateOf(false) }
    BarkCard(Modifier.fillMaxWidth()) {
        Image(painterResource(photo), name, Modifier.fillMaxWidth().height(200.dp), contentScale = ContentScale.Crop)
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Badge(status, if (status == "Missing") Color(0xFFFAE7E1) else Color(0xFFEAF0D6), statusColor)
            Text(name, style = MaterialTheme.typography.titleLarge)
            Text(details, color = gray)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(AppIcon.pin), null, Modifier.size(16.dp), tint = gray)
                Spacer(Modifier.width(8.dp))
                Text(place, color = gray)
            }
            CustomizeOutlineButton("View Details  →", {if(status == "Found") showDialogFound = true else showDialog = true}, Modifier.fillMaxWidth())
            ReportDetailsDialog(status, showDialog, onClick = { showDialog = false })
            ReportDetailsDialog(status, showDialogFound, onClick = { showDialogFound = false })
        }
    }
}
