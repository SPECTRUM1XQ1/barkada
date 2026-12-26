package com.example.barkada

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.barkada.components.navigation.SideBAr
import com.example.barkada.components.navigation.TopBar
@Composable
@Preview
fun App() {
    Row {
        SideBAr()
        Column {
            TopBar()
        }
    }
}
