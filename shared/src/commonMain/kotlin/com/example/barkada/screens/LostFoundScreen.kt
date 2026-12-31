package com.example.barkada.screens

import barkada.shared.generated.resources.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.buttons.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barkada.components.buttons.TabButton
import com.example.barkada.components.cards.FilterCard
import com.example.barkada.components.cards.LostPetCard
import com.example.barkada.components.header.PageHeader

@Composable
fun LostFoundScreen() {
    var tab by remember { mutableStateOf("Missing") }
    ScreenColumn() {
        PageHeader("COMMUNITY ASSISTANCE", "Lost & Found Pets",
            "Help pets find their way back to their families.",
            buttonText = "Report Missing Pet", secondButton = "Report Found Pet", onClick = {println("Report Missing Pet Clicked")},
            secondOnClick = {println("Report Found Pet Clicked")})
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TabButton("Missing Pets", tab == "Missing") { tab = "Missing" }
            TabButton("Found Pets", tab == "Found") { tab = "Found" }
        }
        FilterCard()
        BoxWithConstraints {
            val column = if(maxWidth < 600.dp) 1 else 2
            FlowRow(maxItemsInEachRow = column, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                LostPetCard("Missing", "Sunny", "Golden Retriever · Dog · Dec 29", "Quezon City")
            }
        }
    }
}