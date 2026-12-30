package com.example.barkada.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.cards.PetCard
import com.example.barkada.components.header.Header
import com.example.barkada.components.header.PageHeader

@Composable
fun MyPetsScreen() {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PageHeader("YOUR PETS", "My Pets", "All your furry companions in one place.")
            Button(onClick = {}) { Text("+ Add New Pet") }
            BoxWithConstraints{
                val columns = if (maxWidth < 600.dp) 1 else 2
                FlowRow(maxItemsInEachRow = columns, verticalArrangement = Arrangement.spacedBy(12.dp)){
                    PetCard("Milo", "Golden Retriever", "Dog · 3 years", Modifier.weight(1f))
                    PetCard("Luna", "Orange Tabby Cat", "Cat - 3 years", Modifier.weight(1f))
                }
            }
        }
    }
}