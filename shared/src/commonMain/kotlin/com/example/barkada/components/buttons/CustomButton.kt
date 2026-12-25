package com.example.barkada.components.buttons

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.barkada.design.colors.AppColors

@Composable
fun AddPetButton(text : String, onClick: () -> Unit){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            contentColor = AppColors.Primary
        )
    ){
        Text("Add Pet");
    }
}