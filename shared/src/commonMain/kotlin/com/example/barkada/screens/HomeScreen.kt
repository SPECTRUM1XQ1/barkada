package com.example.barkada.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.App
import com.example.barkada.components.cards.Announcement
import com.example.barkada.components.cards.PetCard
import com.example.barkada.components.cards.PostCard
import com.example.barkada.components.cards.PostComposer
import com.example.barkada.components.cards.QuickAccessCard
import com.example.barkada.components.cards.ReminderCard
import com.example.barkada.components.header.CustomizeSectionHeader
import com.example.barkada.components.header.Header
import com.example.barkada.components.icons.IconBox
import com.example.barkada.components.icons.topbar.AppIcon

@Composable
fun HomeScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Hero banner")
        Spacer(Modifier.height(16.dp))

        Row(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            // LEFT
            Column(Modifier.weight(553f)) {
                    CustomizeSectionHeader(AppIcon.notificationIcon,"My Pets", "+ Add Pet", onClick = { println("Add Pet Clicked") })
                    Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    PetCard("Milo", "Golden Retriever", "Dog", Modifier.weight(1f))
                    PetCard("Luna", "Orange Tabby Cat", "Cat", Modifier.weight(1f))
                }
                Spacer(Modifier.height(24.dp))
                CustomizeSectionHeader(AppIcon.notificationIcon,"Community Feed", "View Feed", onClick = { println("View Feed Clicked") })
                Spacer(Modifier.height(12.dp))
                PostComposer()

                Column {
                    Spacer(Modifier.height(12.dp))
                    PostCard("MS", "Mike Santos", "Today", "A little sunshine and a lot of tails wags at the park today Milo definitely made more friends that I dis!", 24, 0)
                }
            }
            // RIGHT
            Column(Modifier.weight(335f)) {
                CustomizeSectionHeader(AppIcon.notificationIcon,"Upcoming Reminders", "View All", onClick = { println("View All Clicked") })
                Spacer(Modifier.height(12.dp))
                Card(Modifier.fillMaxWidth()) {
                    ReminderCard("Anti-rabies vaccine", "Milo · Dec 28")
                    HorizontalDivider()
                    ReminderCard("Annual Wellness Check", "Lina - Jan 4")
                }
                Spacer(Modifier.height(12.dp))

                Header(AppIcon.notificationIcon,"Quick Access")
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    QuickAccessCard("Pet Care", "Health & vaccines", Modifier.weight(1f), onCLick = {println("Pet Care Click")})
                    QuickAccessCard("Lost & Found", "Help a pet get home", Modifier.weight(1f), onCLick = {println("Lost and Find Clicked")})
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    QuickAccessCard("Adoption", "Find New Friend",    Modifier.weight(1f),  onCLick = {println("Adoption Click")})
                    QuickAccessCard("My Pets",  "Manage Pet Profile", Modifier.weight(1f),  onCLick = {println("My ClickedClicked")})
                }
                Spacer(Modifier.height(12.dp))
                Header(AppIcon.notificationIcon,"Announcement")
                Spacer(Modifier.height(12.dp))
                Announcement("COMMUNITY NOTICE", "Help Keep BARKada", "Share kind updates and only post contact details you're comfortable sharing.\"")
            }
        }
    }
}