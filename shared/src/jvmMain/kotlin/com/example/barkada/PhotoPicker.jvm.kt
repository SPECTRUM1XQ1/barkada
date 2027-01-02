package com.example.barkada

import androidx.compose.runtime.Composable

@Composable
actual fun rememberPhotoPicker(onPicked: (ByteArray) -> Unit): () -> Unit = {}