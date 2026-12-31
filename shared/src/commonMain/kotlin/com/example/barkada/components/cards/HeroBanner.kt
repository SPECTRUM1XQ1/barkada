package com.example.barkada.components.cards

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.*
import androidx.compose.foundation.text.input.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.layout.*
import org.jetbrains.compose.resources.*
import barkada.shared.generated.resources.*
import com.example.barkada.components.buttons.*
import com.example.barkada.components.cards.*
import com.example.barkada.components.header.*
import com.example.barkada.components.icons.*
import com.example.barkada.components.navigation.*
import com.example.barkada.design.fonts.*
import com.example.barkada.screens.*

@Composable
fun HeroBanner() {
    val color = MaterialTheme.colorScheme
    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Color(0xFFE6EBBD))) {
        Image(painterResource(Res.drawable.dogs_and_cats), null, Modifier.matchParentSize(),
            contentScale = ContentScale.Crop, alignment = Alignment.CenterEnd, alpha = 0.18f)
        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(Modifier.background(Color(0xFFF5F8DB), CircleShape).border(1.dp, Color(0xFFD0DBA2), CircleShape)
                .padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(AppIcon.paw), null, Modifier.size(14.dp), tint = color.tertiary)
                Spacer(Modifier.width(8.dp))
                Text("THE NEIGHBORHOOD PET CLUB", color = color.tertiary, style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp)
            }
            Text(buildAnnotatedString {
                append("A community that cares for ")
                withStyle(SpanStyle(color = color.tertiary)) { append("every paw.") }
            }, style = MaterialTheme.typography.headlineLarge)
            Text("Care for your pets, meet fellow pet lovers, and help more tails find their way home.",
                color = color.onSurfaceVariant)
            CustomizeButton("Explore Community", onClick = {}, trailing = AppIcon.arrow)
        }
    }
}
