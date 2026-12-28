package com.example.barkada.screens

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
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageHeader("ADOPTION", "Find Your New Best Friend!",
            "Meet dogs and cats looking for a place to call home.",
            buttonText = "+ List a Pet")
        FilterCard(showAge = true)
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            LostPetCard("Available", "Ginger", "Domestic Shorthair - 1 year - Female",
                "Pasig", Color(0xFF4C6630))
            LostPetCard("Available", "Biscuit", "Golden Retriever - 3 years - Male ",
                "Quezon City", Color(0xFF4C6630))
        }
    }
}