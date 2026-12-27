package com.example.barkada.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barkada.components.cards.PostCard
import com.example.barkada.components.cards.PostComposer
import com.example.barkada.components.header.PageHeader

@Composable
fun CommunityScreen() {
    Column(
        Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PageHeader("FROM THE PACK", "Community Feed",
            "A place to share the little moments that make life with pets better.")
        PostComposer()      // the typing box
            PostCard("MS", "Mia Santos", "Today",
            "A little sunshine and a lot of tail wags at the park today. Milo definitely made more friends than I did!",
            24, 0)
        PostCard("PR", "Paolo Reyes", "Yesterday",
            "Luna has officially claimed the sunny spot by the window. What’s your pet’s favorite nap spot",
            12, 0)
    }
}