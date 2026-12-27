package com.example.barkada.components.header

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.buttons.CustomizeTextButton
import com.example.barkada.components.icons.IconBox
import com.example.barkada.components.icons.topbar.AppIcon
import jdk.jfr.Description
import org.jetbrains.compose.resources.DrawableResource

@Composable
fun CustomizeSectionHeader(icon: DrawableResource,title: String, action: String, onClick: () -> Unit){
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        IconBox(icon)
        Spacer(Modifier.width(12.dp))
        Text(title, Modifier.weight(1f), fontSize = 20.sp ,fontWeight = FontWeight.Bold)
        TextButton(onClick){
            Text(action)
        }
    }
}
@Composable
fun IconHeader(icon:  DrawableResource, title: String){
    IconBox(icon)
    Spacer(Modifier.width(12.dp))
    Text(title, fontSize = 20.sp ,fontWeight = FontWeight.Bold)
}


@Composable
fun Header(title: String){
    Text(title, fontSize = 20.sp ,fontWeight = FontWeight.Bold)
}

@Composable
fun PageHeader(label: String, title: String, subtitle: String, description: String, buttonText: String, onClick: () -> Unit) {
    Row {
        Column {
            Text(label)
            Text(title, fontSize = 24.sp ,fontWeight = FontWeight.Bold)
            Text(subtitle)
        }
        CustomizeTextButton(AppIcon.notificationIcon, description, buttonText, onClick)
    }
}