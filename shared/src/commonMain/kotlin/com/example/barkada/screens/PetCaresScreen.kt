package com.example.barkada.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.barkada.components.cards.ReminderCard
import com.example.barkada.components.header.Header
import com.example.barkada.components.header.PageHeader

@Composable
fun PetCareScreen() {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Row {
            PageHeader("HEALTH & WELLNESS", "Pet Care",
                "Store vaccination records and schedule checkups. No veterinary advice is provided.",
                "+ Record or Reminder") {}
        }

        Spacer(Modifier.height(24.dp))
        Text("Select Pet", fontWeight = FontWeight.Bold)
        OutlinedButton(onClick = {}) { Text("All pets ▾") }   // dropdown later
        Spacer(Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(Modifier.weight(1f)) {
                Header("Upcoming vaccines & checkups")
                Spacer(Modifier.height(12.dp))
                Card {
                    ReminderCard("Anti Rabies Vaccine", "Milo - Dec 31", "Upcoming")
                    HorizontalDivider()
                    ReminderCard("Annual Wellness Check", "Luna - Jan 7", "Upcoming")
                }
            }
            Column(Modifier.weight(1f)) {
                Header("Vaccination records & health history")
                Spacer(Modifier.height(12.dp))
                Card {
                    ReminderCard("DHPP booster", "Milo · Dec 14", "Complete")
                }
            }
        }
    }
}