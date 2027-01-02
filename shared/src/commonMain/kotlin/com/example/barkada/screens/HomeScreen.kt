package com.example.barkada.screens

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import barkada.shared.generated.resources.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.buttons.*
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
        Text("Hello, Pet Lover!", style = MaterialTheme.typography.headlineSmall)
        Text("You’re browsing a sample dashboard.", color = MaterialTheme.colorScheme.onSurfaceVariant)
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
    var showDialog by remember { mutableStateOf(false) }
    var petName by remember { mutableStateOf("Pet Name") }
    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CustomizeSectionHeader(AppIcon.paw, "My Pets", "+  Add Pet", onClick = {})
        FlowRow(                          // only the two cards go inside
            maxItemsInEachRow = 1,  // 1 = stacked, like your phone design
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PetCard("Milo", "Golden Retriever", "Dog", Modifier.weight(1f))
            PetCard("Luna", "Domestic Shorthair", "Cat", Modifier.weight(1f), Res.drawable.luna)
        }
        Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Spacer(Modifier.height(24.dp))
            CustomizeSectionHeader(Res.drawable.ic_users,"Community Feed", "View Feed  →", onClick = { println("View Feed Clicked") })
            Spacer(Modifier.height(12.dp))

            PostComposer()

            Spacer(Modifier.height(12.dp))
            PostCard("MS", "Mia Santos", "Today", "A little sunshine and a lot of tail wags at the park today. Milo definitely made more friends than I did!", 24, 0)
        }
    }
}

@Composable
fun RightSection(modifier: Modifier) {
    Column(modifier) {
        Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            CustomizeSectionHeader(Res.drawable.ic_calendar,"Upcoming Reminders", "View All  →", onClick = { println("View All Clicked") })
            BarkCard(Modifier.fillMaxWidth()) {
                ReminderCard("Anti-rabies vaccine", "Milo · Dec 28", "Upcoming")
                HorizontalDivider()
                ReminderCard("Annual Wellness Check", "Luna · Jan 4", "Upcoming", Res.drawable.ic_calendar, Color(0xFFFDF0D9))
            }
            Spacer(modifier.height(6.dp))
            IconHeader(Res.drawable.ic_zap,"Quick Access")
            Spacer(modifier.height(6.dp))
            Row(Modifier.height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickAccessCard("Pet Care", "Health & vaccines", Modifier.weight(1f).fillMaxHeight(), Res.drawable.ic_heart_pulse, onCLick = {println("Pet Care Click")})
                QuickAccessCard("Lost & Found", "Help a pet get home", Modifier.weight(1f).fillMaxHeight(), AppIcon.pin, Color(0xFFFDF0D9), onCLick = {println("Lost and Find Clicked")})
            }
            Row(Modifier.height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickAccessCard("Adoption", "Find a new friend", Modifier.weight(1f).fillMaxHeight(), AppIcon.heart, Color(0xFFF9E9E3),  onCLick = {println("Adoption Click")})
                QuickAccessCard("My Pets",  "Manage pet profiles", Modifier.weight(1f).fillMaxHeight(),  onCLick = {println("My ClickedClicked")})
            }
            Spacer(modifier.height(6.dp))
            IconHeader(Res.drawable.ic_megaphone,"Announcements")
            Spacer(modifier.height(6.dp))
            Announcement("COMMUNITY NOTE", "Help keep BARKada welcoming" ,"Share kind updates and only post contact details you're comfortable sharing.")
        }
    }
}