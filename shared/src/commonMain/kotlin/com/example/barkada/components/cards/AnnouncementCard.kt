package com.example.barkada.components.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Announcement(tags: String, title: String, message: String){
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding((16.dp))) {
            Text(title, fontSize = 12.sp ,fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(tags, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(message)
        }
    }
}