package com.example.barkada

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import barkada.shared.generated.resources.Res
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
expect fun rememberPhotoPicker(onPicked: (ByteArray) -> Unit): () -> Unit


@Composable
fun BarkImage(image: DrawableResource, modifier: Modifier = Modifier){
    Image(
    painter = painterResource(image),
    contentDescription = "Found cat",
    modifier = Modifier
    .fillMaxWidth()
    .aspectRatio(1.25f)                  // width is 1.25 × height
    .clip(RoundedCornerShape(16.dp)),  // rounded corners, try 16
    contentScale = ContentScale.Crop     // fill the box, cut the extra
    )
}
