package com.example.barkada.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.cards.Announcement
import com.example.barkada.components.cards.BarkCard
import com.example.barkada.components.cards.HeroBanner
import com.example.barkada.components.cards.PetCard
import com.example.barkada.components.cards.PostCard
import com.example.barkada.components.cards.PostComposer
import com.example.barkada.components.cards.QuickAccessCard
import com.example.barkada.components.cards.ReminderCard
import com.example.barkada.components.header.CustomizeSectionHeader
import com.example.barkada.components.header.IconHeader
import com.example.barkada.components.icons.AppIcon

@Composable
fun HomeScreen() {
    ScreenColumn() {
        HeroBanner()
        Spacer(Modifier.height(16.dp))
        BoxWithConstraints {
            if (maxWidth < 600.dp) {
                Column {                                   // stack them
                    LeftSection(Modifier.fillMaxWidth())
                    Spacer(Modifier.height(24.dp))
                    RightSection(Modifier.fillMaxWidth())
                }
            } else {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    LeftSection(Modifier.weight(553f))
                    RightSection(Modifier.weight(335f))
                }
            }
        }
    }
}
@Composable
fun LeftSection(modifier: Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CustomizeSectionHeader(AppIcon.notification, "My Pets", "+ Add Pet", onClick = { println("Add Pet Clicked") })
        FlowRow(                          // only the two cards go inside
            maxItemsInEachRow = 1,  // 1 = stacked, like your phone design
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PetCard("Milo", "Golden Retriever", "Dog", Modifier.weight(1f))
            PetCard("Luna", "Orange Tabby Cat", "Cat", Modifier.weight(1f))
        }
        Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Spacer(Modifier.height(24.dp))
            CustomizeSectionHeader(AppIcon.notification,"Community Feed", "View Feed", onClick = { println("View Feed Clicked") })
            Spacer(Modifier.height(12.dp))

            PostComposer()

            Spacer(Modifier.height(12.dp))
            PostCard("MS", "Mike Santos", "Today", "A little sunshine and a lot of tails wags at the park today Milo definitely made more friends that I dis!", 24, 0)
        }
    }
}

@Composable
fun RightSection(modifier: Modifier) {
    Column(modifier) {
        Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            CustomizeSectionHeader(AppIcon.notification,"Upcoming Reminders", "View All", onClick = { println("View All Clicked") })
            BarkCard(Modifier.fillMaxWidth()) {
                ReminderCard("Anti-rabies vaccine", "Milo · Dec 28", "Upcoming")
                HorizontalDivider()
                ReminderCard("Annual Wellness Check", "Lina - Jan 4", "Upcoming")
            }
            Spacer(modifier.height(6.dp))
            IconHeader(AppIcon.notification,"Quick Access")
            Spacer(modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickAccessCard("Pet Care", "Health & vaccines",       Modifier.weight(1f).fillMaxHeight(), onCLick = {println("Pet Care Click")})
                QuickAccessCard("Lost & Found", "Help a pet get home", Modifier.weight(1f).fillMaxHeight(), onCLick = {println("Lost and Find Clicked")})
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickAccessCard("Adoption", "Find New Friend",    Modifier.weight(1f).fillMaxHeight(),  onCLick = {println("Adoption Click")})
                QuickAccessCard("My Pets",  "Manage Pet Profile", Modifier.weight(1f).fillMaxHeight(),  onCLick = {println("My ClickedClicked")})
            }
            Spacer(modifier.height(6.dp))
            IconHeader(AppIcon.notification,"Announcement")
            Spacer(modifier.height(6.dp))
            Announcement("COMMUNITY NOTICE", "Help Keep BARKada" ,"Share kind updates and only post contact details you're comfortable sharing.\"")
        }
    }
}

