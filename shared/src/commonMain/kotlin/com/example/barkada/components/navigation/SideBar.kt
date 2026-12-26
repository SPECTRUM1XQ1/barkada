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
fun SideBAr(){
    Column(Modifier.width(220.dp).fillMaxHeight()) {
        AppIcon.AppLogo()
        CustomizeTextButton(AppIcon.homeIcon, "Home",        "Home",        onClick = {println("Home Clicked Clicked")})
        CustomizeTextButton(AppIcon.homeIcon, "My Pets",     "My Pets",     onClick = {println("My Pets Clicked")})
        CustomizeTextButton(AppIcon.homeIcon, "Pet Care",    "Pet Care",    onClick = {println("Pet Care Clicked")})
        CustomizeTextButton(AppIcon.homeIcon, "Community",   "Community",   onClick = {println("Community Clicked")})
        CustomizeTextButton(AppIcon.homeIcon, "Lost & Found","Lost & Lost", onClick = {println("Lost & Lost Clicked")})
        CustomizeTextButton(AppIcon.homeIcon, "Adoption"    ,"Adoption",    onClick = {println("Adoption Clicked")})
        CustomizeTextButton(AppIcon.homeIcon, "Profile"     ,"Profile",     onClick = {println("Profile Clicked")})

        Spacer(Modifier.weight(1f))
        StaffLabel()
    }
}
