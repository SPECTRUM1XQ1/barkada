package com.example.barkada.screens

import barkada.shared.generated.resources.*
import com.example.barkada.components.buttons.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.barkada.components.BarkDropdown
import com.example.barkada.components.CustomizeOutlineTextField
import com.example.barkada.components.cards.FilterCard
import com.example.barkada.components.cards.LostPetCard
import com.example.barkada.components.dialog.AdoptionListingDialog
import com.example.barkada.components.dialog.BarkDialog
import com.example.barkada.components.header.PageHeader
import com.example.barkada.rememberPhotoPicker

@Composable
fun AdoptionScreen() {
    var showDialog by remember { mutableStateOf(false) }
    ScreenColumn(){
        PageHeader("ADOPTION", "Find Your New Best Friend!",
            "Meet dogs and cats looking for a place to call home.",
            buttonText = "+  List a Pet", onClick ={showDialog = true})
        AdoptionListingDialog(showDialog, onClosed = {showDialog = false})
        FilterCard(showAge = true)
        LostPetCard("Available", "Ginger", "Domestic Shorthair · 1 year · Female", "Pasig", Color(0xFF3D5420), Res.drawable.luna)
        LostPetCard("Available", "Biscuit", "Golden Retriever · 3 years · Male", "Quezon City", Color(0xFF3D5420))
    }
}
