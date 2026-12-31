package com.example.barkada.components.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedToggleButtonDefaults.border
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.DropShadowScope
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barkada.design.colors.BarkTheme
import com.example.barkada.design.fonts.manropeFontFamily
import com.example.barkada.design.fonts.dmScansFontFamily

@Composable
fun PetCard(name: String, breed: String, type: String, modifier: Modifier = Modifier) {
    BarkCard(modifier = modifier.clickable(onClick = {}).barkShadow()) {
        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(64.dp).background(Color.LightGray))  // photo placeholder
            Column(Modifier.weight(1f)){
                Text(name, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, fontFamily = manropeFontFamily())
                Text(breed, fontSize = 14.sp, fontWeight = FontWeight(400),     fontFamily = dmScansFontFamily())
                Text(type, fontSize = 14.sp, fontWeight =  FontWeight(400),     fontFamily = dmScansFontFamily())
            }
            Text(">", fontSize = 24.sp, color = MaterialTheme.colorScheme.onSurfaceVariant  )
        }
    }
}
