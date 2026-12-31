package com.example.barkada.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PostCard(initials: String, name: String, date: String, caption: String, likes: Int, comments: Int) {
    BarkCard(Modifier.fillMaxWidth()) {
        Column {
            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(initials)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(name, fontWeight = FontWeight.Bold)
                    Text(date)
                }
                Text("Sample")
            }

            Text(caption, Modifier.padding(horizontal = 12.dp))
            Spacer(Modifier.height(12.dp))

            // photo placeholder
            Box(
                Modifier.fillMaxWidth().height(220.dp).background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Text("Photo")
            }

            Row (Modifier.padding(horizontal = 4.dp)) {
                TextButton(onClick = {}) { Text("♡ $likes") }
                TextButton(onClick = {}) { Text("$comments Comments") }
            }
        }
    }
}