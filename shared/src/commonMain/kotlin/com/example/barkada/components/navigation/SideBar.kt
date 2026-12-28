package com.example.barkada.components.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barkada.components.buttons.CustomizeTextButton
import com.example.barkada.components.icons.sidebar.AppIcon
import com.example.barkada.components.icons.sidebar.StaffLabel

@Composable
fun SideBAr(onNavigate: (String) -> Unit){
    Column(Modifier.width(220.dp).fillMaxHeight()) {
        AppIcon.AppLogo()
        CustomizeTextButton(AppIcon.homeIcon, "Home",        "Home",        onClick = {onNavigate("Home")})
        CustomizeTextButton(AppIcon.homeIcon, "My Pets",     "My Pets",     onClick = {onNavigate("My Pets")})
        CustomizeTextButton(AppIcon.homeIcon, "Pet Care",    "Pet Care",    onClick = {onNavigate("Pet Care")})
        CustomizeTextButton(AppIcon.homeIcon, "Community",   "Community",   onClick = {onNavigate("Community")})
        CustomizeTextButton(AppIcon.homeIcon, "Lost & Found","Lost & Lost", onClick = {onNavigate("Lost & Lost")})
        CustomizeTextButton(AppIcon.homeIcon, "Adoption"    ,"Adoption",    onClick = {onNavigate("Adoption")})
        CustomizeTextButton(AppIcon.homeIcon, "Profile"     ,"Profile",     onClick = {onNavigate("Profile")})

        Spacer(Modifier.weight(1f))
        StaffLabel()
    }
}
