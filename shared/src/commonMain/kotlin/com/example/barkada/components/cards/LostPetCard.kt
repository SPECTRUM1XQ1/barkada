package com.example.barkada.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LostPetCard(status: String, name: String, details: String, place: String, statusColor: Color = Color.Red) {
    BarkCard(Modifier.fillMaxSize().clickable(onClick = {})) {
        Box(Modifier.fillMaxWidth().height(160.dp).background(Color.LightGray))
        Column(Modifier.padding(16.dp)) {
            Text(status, color = Color.Red, fontSize = 12.sp)
            Text(name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(details, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(place)
            OutlinedButton(onClick = {println("View Details CLiked")}, modifier = Modifier.fillMaxWidth()) {
                Text("View Details →")
            }
        }
    }
}