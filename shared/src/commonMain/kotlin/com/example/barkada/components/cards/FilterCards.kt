package com.example.barkada.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun FilterCard(showAge: Boolean = false){
    val search = rememberTextFieldState()
    val location = rememberTextFieldState()
    BarkCard(Modifier.fillMaxWidth()) {
        BoxWithConstraints {
            val column = if (maxWidth < 600.dp) 1 else 2
            FlowRow( modifier = Modifier.padding(16.dp), maxItemsInEachRow = column, verticalArrangement = Arrangement.spacedBy(12.dp)){
                Column(Modifier.weight(1f)) {
                    Text("Search", fontWeight = FontWeight.Bold)
                    SmallTextField(search, "Name, breed or area", Modifier.fillMaxWidth())
                }
                Column(Modifier.weight(1f)) {
                    Text("Species", fontWeight = FontWeight.Bold)
                    OutlinedButton(onClick = {}, shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp)) {
                        Text("All species ▾")
                    }
                }
                Column(Modifier.weight(1f)) {
                    Text("Location", fontWeight = FontWeight.Bold)
                    SmallTextField(location, "Any location", Modifier.fillMaxWidth())
                }
                if (showAge){
                    Column(Modifier.weight(1f)) {
                        Text("Age", fontWeight = FontWeight.Bold)
                        OutlinedButton(onClick = {}, shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)){
                            Text("Any Age")
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun SmallTextField(
    state: TextFieldState,
    placeholder: String, modifier: Modifier = Modifier
) {
    BasicTextField(
        state = state,
        lineLimits = TextFieldLineLimits.SingleLine,
        textStyle = TextStyle(fontSize = 14.sp),
        modifier = modifier
            .height(48.dp)
            .background(Color(0xFFFAFAF5), RoundedCornerShape(12.dp))
            .border(1.dp, Color(0xFFE7E9DF), RoundedCornerShape(12.dp)),
        decorator = { innerTextField ->
            Box(Modifier.padding(horizontal = 12.dp), contentAlignment = Alignment.CenterStart) {
                if (state.text.isEmpty()) Text(placeholder, fontSize = 14.sp, color = Color(0xFF59604E))
                innerTextField()
            }
        }
    )
}