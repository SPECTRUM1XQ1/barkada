package com.example.barkada.screens

import barkada.shared.generated.resources.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.buttons.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.barkada.components.cards.FilterCard
import com.example.barkada.components.cards.LostPetCard
import com.example.barkada.components.header.PageHeader

@Composable
fun AdoptionScreen() {
    ScreenColumn(){
        PageHeader("ADOPTION", "Find Your New Best Friend!",
            "Meet dogs and cats looking for a place to call home.",
            buttonText = "+  List a Pet")
        FilterCard(showAge = true)
        LostPetCard("Available", "Ginger", "Domestic Shorthair · 1 year · Female", "Pasig", Color(0xFF3D5420), Res.drawable.luna)
        LostPetCard("Available", "Biscuit", "Golden Retriever · 3 years · Male", "Quezon City", Color(0xFF3D5420))
    }
}
