package com.example.barkada.components.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.barkShadow() = dropShadow(
    shape = RoundedCornerShape(20.dp),
    shadow = Shadow(
        radius = 8.dp,
        color = Color(0xFF26330C).copy(alpha = .024f),
        offset = DpOffset(x = 0.dp, y = 2.dp)
    ))


@Composable
fun BarkCard(modifier: Modifier = Modifier, containerColor: Color = MaterialTheme.colorScheme.surface ,content: @Composable ColumnScope.()-> Unit){
    Card(
        modifier = modifier.barkShadow(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        content = content
    )
}