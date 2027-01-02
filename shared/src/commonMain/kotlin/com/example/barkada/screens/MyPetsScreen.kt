package com.example.barkada.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.*
import androidx.compose.foundation.text.input.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.layout.*
import org.jetbrains.compose.resources.*
import barkada.shared.generated.resources.*
import com.example.barkada.components.buttons.*
import com.example.barkada.components.cards.*
import com.example.barkada.components.dialog.AddPetDialog
import com.example.barkada.components.header.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.navigation.*
import com.example.barkada.design.fonts.*
import com.example.barkada.screens.*
import kotlinx.coroutines.sync.Mutex

@Composable
fun MyPetsScreen() {
    var showDialog by remember { mutableStateOf(false) }
    ScreenColumn {
        PageHeader("YOUR PETS", "My Pets", "All your furry companions in one place.")
        CustomizeButton("Add New Pet", onClick = {showDialog = true}, icon = AppIcon.plus)
        Spacer(Modifier.height(8.dp))
        PetCard("Milo", "Golden Retriever", "Dog · 3 years")
        PetCard("Luna", "Domestic Shorthair", "Cat · 2 years", photo = Res.drawable.luna)
        AddPetDialog(showDialog, onClosed = {showDialog = false})
    }
}


@Composable
fun PetDetails(label: String, value: String, modifier: Modifier = Modifier){
    Column(modifier = modifier) {
        Text(label, fontWeight =  FontWeight.Bold)
        Text(value, style = MaterialTheme.typography.bodySmall,  color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}