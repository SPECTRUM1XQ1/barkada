package com.example.barkada.components.buttons

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barkada.design.colors.AppColors
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun CustomizeButton(text : String, onClick: () -> Unit){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            contentColor = AppColors.Primary
        )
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