package com.example.barkada.components.cards

import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import barkada.shared.generated.resources.Res
import org.jetbrains.compose.resources.painterResource
import barkada.shared.generated.resources.dogs_and_cats
import com.example.barkada.components.buttons.CustomizeButton

@Composable
fun HeroBanner() {
    val color = MaterialTheme.colorScheme
    Row(
        Modifier.fillMaxWidth()
            .heightIn(min = 300.dp)
            .background(color.primaryContainer, RoundedCornerShape(24.dp))
    ) {
        Column(
            Modifier.weight(1f).padding(20.dp),
        ) {
            Text("THE NEIGHBORHOOD PET CLUB",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = color.onPrimaryContainer,
                modifier = Modifier.border(1.dp, Color(0xFFD0DBA2),
                    CircleShape).background(Color(0xFFF5F8DB), CircleShape).padding(horizontal = 6.dp, vertical = 2.dp )
            )
            Spacer(Modifier.height(12.dp))
            Text(
                buildAnnotatedString {
                    append("A community that cares for ")
                    withStyle(SpanStyle(color = color.tertiary)) { append("every paw.") } },
                fontSize = 32.sp,
                lineHeight = 36.sp,
                fontWeight = FontWeight.ExtraBold)

                Spacer(Modifier.height(12.dp))
            Text("Care for your pets, meet fellow pet lovers, and help more tails find their way home.",
                color = color.onPrimaryContainer, letterSpacing = (-1).sp)
            Spacer(Modifier.height(20.dp))
            CustomizeButton("Explore Community", onClick = {})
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