package com.example.barkada.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import barkada.shared.generated.resources.Res
import barkada.shared.generated.resources.luna
import com.example.barkada.components.buttons.TabButton
import com.example.barkada.components.cards.FilterCard
import com.example.barkada.components.cards.LostPetCard
import com.example.barkada.components.dialog.ReportPet
import com.example.barkada.components.header.PageHeader

@Composable
fun LostFoundScreen() {
    var tab by remember { mutableStateOf("Missing") }
    var showDialogMissingPet by remember { mutableStateOf(false) }
    var showDialogFoundPet by remember { mutableStateOf(false) }
    ScreenColumn() {
        PageHeader("COMMUNITY ASSISTANCE", "Lost & Found Pets",
            "Help pets find their way back to their families.",
            buttonText = "Report Missing Pet", secondButton = "Report Found Pet", onClick = {showDialogMissingPet = true},
            secondOnClick = {showDialogFoundPet = true})
        ReportPet(true, showDialogFoundPet, onClosed = { showDialogFoundPet = false })
        ReportPet(false, showDialogMissingPet, onClosed = { showDialogMissingPet = false })
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TabButton("Missing Pets", tab == "Missing") { tab = "Missing" }
            TabButton("Found Pets", tab == "Found") { tab = "Found" }
        }
        FilterCard()
        BoxWithConstraints {
            val column = if(maxWidth < 600.dp) 1 else 2
            FlowRow(maxItemsInEachRow = column, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                LostPetCard("Missing", "Sunny", "Golden Retriever · Dog · Dec 29", "Quezon City")
                LostPetCard("Found", "Luna", "Domestic Shorthair · Cat · Dec 2", "Marikina", photo = Res.drawable.luna)
            }
        }
    }
}