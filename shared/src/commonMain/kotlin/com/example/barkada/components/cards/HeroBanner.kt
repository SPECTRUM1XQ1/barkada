package com.example.barkada.components.cards

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import barkada.shared.generated.resources.Res
import org.jetbrains.compose.resources.painterResource
import barkada.shared.generated.resources.dogs_and_cats

@Composable
fun HeroBanner() {
    Row(
        Modifier.fillMaxWidth()
            .height(360.dp)
            .background(Color(0xFFE5EBC0), RoundedCornerShape(24.dp))
    ) {
        Column(
            Modifier.weight(1f).padding(32.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("THE NEIGHBORHOOD PET CLUB", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text("A community that\ncares for every paw.", fontSize = 36.sp, lineHeight = 42.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text("Care for your pets, meet fellow pet lovers, and help more tails find their way home.")
            Spacer(Modifier.height(20.dp))
            Button(onClick = {}) { Text("Explore Community") }
        }
//        Image(
//            painter = painterResource(Res.drawable.____),
//            contentDescription = "A cat and a dog",
//            modifier = Modifier.weight(1f).fillMaxHeight(),
//            contentScale = ContentScale.Fit,
//            alignment = Alignment.BottomEnd
//        )
    }
}