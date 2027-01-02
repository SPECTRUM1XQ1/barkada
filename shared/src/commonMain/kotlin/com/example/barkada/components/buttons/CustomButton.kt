package com.example.barkada.components.buttons

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.graphics.vector.ImageVector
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
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import com.example.barkada.components.cards.barkShadow
import com.example.barkada.design.colors.AppColors
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun CustomizeButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier,
                    icon: DrawableResource? = null, trailing: DrawableResource? = null) {
    Button(onClick, modifier.heightIn(min = 48.dp), shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(horizontal = 16.dp) ) {
        if (icon != null) {
            Icon(painterResource(icon), null, Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
        }
        Text(text)
        if (trailing != null) {
            Spacer(Modifier.width(8.dp))
            Icon(painterResource(trailing), null, Modifier.size(18.dp))
        }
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
fun CustomizeOutlineButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(onClick, modifier.heightIn(min = 48.dp), shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.tertiary),
        contentPadding = PaddingValues(16.dp)) {
        Text(label)
    }
}

@Composable
fun CustomizeOutlineButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: DrawableResource? = null,
    iconContentDescription: String? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.tertiary
        ),
        contentPadding = PaddingValues(16.dp)
    ) {
        Text(label)
        Spacer(Modifier.weight(1f))
        if (icon != null) {
            Icon(
                painter = painterResource(icon),
                contentDescription = iconContentDescription,
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
        }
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
    OutlinedButton(onClick, Modifier.heightIn(min = 48.dp), shape = RoundedCornerShape(12.dp),
        border = if (selected) null else ButtonDefaults.outlinedButtonBorder(),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
            contentColor = if (selected) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurface)) {
        Text(label)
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