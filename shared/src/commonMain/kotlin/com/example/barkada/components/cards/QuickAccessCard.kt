package com.example.barkada.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun QuickAccessCard(title: String, subTitle: String, modifier: Modifier = Modifier, onCLick: ()-> Unit){
    BarkCard(modifier = modifier) {
        Column(Modifier.fillMaxWidth().clickable(onClick = onCLick).padding(12.dp)) {
            Box(Modifier.size(40.dp).background((Color.LightGray)))
            Spacer(Modifier.height((12.dp)))
            Text(title, fontWeight = FontWeight.Bold)
            Text(subTitle)
        }
    }
}