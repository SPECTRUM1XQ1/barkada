package com.example.barkada.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Announcement(tags: String, title: String, message: String){
    BarkCard(Modifier.fillMaxWidth(), containerColor = Color(0xFFF2F6E1)) {
        Column(Modifier.padding((16.dp))) {
            Text(tags, Modifier.border(1.dp, Color(0xFFF5F8DB),
                CircleShape).background(Color(0xFFD0DBA2), CircleShape).padding(horizontal = 10.dp, vertical = 2.dp ),
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(message, style = MaterialTheme.typography.bodyMedium)
        }
    }
}