package com.example.barkada.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.cards.PetCard

@Composable
fun MyPetsScreen() {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("YOUR PETS", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("My Pets", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("All your furry companions in one place.")
            }
            Button(onClick = {}) { Text("+ Add New Pet") }
        }

        Spacer(Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            PetCard("Milo", "Golden Retriever", "Dog · 3 years", Modifier.width(240.dp))
            PetCard("Luna", "Orange Tabby Cat", "Cat - 3 years", Modifier.width(240.dp))
        }
    }
}