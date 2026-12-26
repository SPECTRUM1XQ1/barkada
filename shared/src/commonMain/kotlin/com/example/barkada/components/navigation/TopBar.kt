package com.example.barkada.components.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.icons.topbar.AppIcon
import com.example.barkada.components.buttons.*

@Composable
fun TopBar(){
    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text("Hello Pet Lover", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Here What's Happening Today")
        }
        CustomizeOutlineButton("Demo Preview", onClick = { println("Demo Preview CLiked") })
        CustomizeIconButton(AppIcon.notificationIcon,"Notification" ,onClick = {println("Notification Clicked")})
        CustomizeIconButton(AppIcon.notificationIcon, "User Account", onClick = {println("Account Clicked") })
    }
}