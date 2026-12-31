package com.example.barkada.components.header

import androidx.compose.foundation.background
import androidx.compose.foundation.indication
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.components.buttons.CustomizeButton
import com.example.barkada.components.buttons.CustomizeTextButton
import com.example.barkada.components.icons.IconBox
import com.example.barkada.components.icons.AppIcon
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
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        IconBox(icon)
        Spacer(Modifier.width(12.dp))
        Text(title, fontSize = 20.sp ,fontWeight = FontWeight.Bold)
    }
}


@Composable
fun Header(title: String){
    Text(title, fontSize = 20.sp ,fontWeight = FontWeight.Bold)
}

@Composable
fun PageHeader(
    label: String, title: String, subtitle: String, buttonText:
    String? = null,secondButton: String? = null,onClick: () -> Unit = {}, secondOnClick: ()-> Unit = {}) {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(title, style = MaterialTheme.typography.headlineMedium, letterSpacing = (-1.35).sp)
            Text(subtitle)
    }
    Row(verticalAlignment = Alignment.CenterVertically){
        if (buttonText != null) {
            Button(onClick = onClick, contentPadding = PaddingValues(horizontal = 6.dp)) {
                Text(buttonText)
            }
        }
        if (secondButton != null){
            OutlinedButton(onClick = secondOnClick){
                Text(secondButton)
            }
        }
    }
}