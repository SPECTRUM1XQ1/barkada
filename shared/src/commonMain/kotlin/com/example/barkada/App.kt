package com.example.barkada

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import com.example.barkada.components.buttons.AddPetButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    Column{
        Text("Hello Pet Lover")
        Text("Here's what's happening with your pack today")
    }
}
