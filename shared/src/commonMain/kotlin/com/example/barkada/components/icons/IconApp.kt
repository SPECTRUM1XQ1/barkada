package com.example.barkada.components.icons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import barkada.shared.generated.resources.Res
import barkada.shared.generated.resources.ic_bell
import barkada.shared.generated.resources.ic_home
import org.jetbrains.compose.resources.painterResource

object AppIcon{
    val homeIcon = Res.drawable.ic_home
    val notification = Res.drawable.ic_bell
    @Composable
    fun AppLogo() {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(Res.drawable.ic_home),
                contentDescription = "BARKada logo",
                modifier = Modifier.size(40.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("BARKada", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun StaffLabel(){
    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(AppIcon.homeIcon),
            contentDescription = null
        )
        Spacer(Modifier.width(12.dp))
        Text("Staff Workplace")
    }
}
