package com.example.barkada.components.buttons

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.barkada.design.colors.AppColors
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun CustomizeButton(text : String, onClick: () -> Unit, modifier: Modifier = Modifier){
    Button(
        onClick = onClick,
        modifier
    ){
        Text(text);
    }
}

@Composable
fun CustomizeIconButton(icon: DrawableResource, description: String, onClick: () -> Unit){
    IconButton(
        onClick = onClick
    ){
        Icon(
            painter = painterResource(icon),
            contentDescription = description,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun CustomizeOutlineButton(label : String, onClick: () -> Unit){
    OutlinedButton(
        onClick = onClick
    ){
        Text(label)
    }
}

@Composable
fun CustomizeTextButton(icon : DrawableResource, description : String ,label: String, onClick: () -> Unit){
    TextButton(
        onClick = onClick,
        colors =  ButtonDefaults.textButtonColors(containerColor = MaterialTheme.colorScheme.onPrimary)
    ){
        Icon(
            painter = painterResource(icon),
            contentDescription = description,
            tint = Color.Black
        )
        Spacer(Modifier.width((12.dp)))
        Text(label, modifier = Modifier.weight(1f))
    }
}
@Composable
fun TabButton(label: String, selected: Boolean, onClick: () -> Unit) {
    if (selected) {
        Button(onClick = onClick) { Text(label) }
    } else {
        OutlinedButton(onClick = onClick) { Text(label) }   // the bordered one
    }
}

@Composable
fun ProfileButton(label: String, modifier: Modifier = Modifier,
                  color: Color = Color(0xFF4C6630), onClick: () -> Unit) {
    OutlinedButton(onClick = onClick, modifier = modifier, shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = color)) {
        Text(label)
    }
}