package com.example.barkada.components.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import barkada.shared.generated.resources.Res
import barkada.shared.generated.resources.luna
import barkada.shared.generated.resources.milo
import com.example.barkada.BarkImage
import com.example.barkada.components.AllSpecies
import com.example.barkada.components.BarkDropdown
import com.example.barkada.components.CustomizeOutlineTextField
import com.example.barkada.components.Gender
import com.example.barkada.components.buttons.CustomizeButton
import com.example.barkada.components.buttons.CustomizeOutlineButton
import com.example.barkada.components.cards.BarkCard
import com.example.barkada.components.icons.AppIcon
import com.example.barkada.rememberPhotoPicker
import com.example.barkada.screens.PetDetails
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Composable
fun BarkDialog(
    show : Boolean,
    title: String,
    buttonName: String? = null,
    onSave: ()-> Unit = {},
    onDismiss: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
){
    if (!show) return
    BarkCard {
    Dialog(onDismissRequest = onSave){
        Surface(shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface) {
            Column {
                Row(Modifier.padding(start = 12.dp, end = 8.dp, top = 12.dp, bottom = 12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(title, Modifier.weight(1f), style =  MaterialTheme.typography.titleLarge)
                    TextButton(onClick = onDismiss){ Icon(painter = painterResource(AppIcon.close), contentDescription = "Close") }
                }
                HorizontalDivider()
                Column(Modifier.weight(1f, fill = false)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    content()
                    if (buttonName != null){
                        CustomizeButton(buttonName, onSave, Modifier.fillMaxWidth())
                    }
                }
            }
        }
    }
    }
}


@Composable
fun AdoptionListingDialog(showDialog: Boolean, onClosed: () -> Unit){
    var species by remember { mutableStateOf("All Species") }
    val petName = rememberTextFieldState()
    val breed = rememberTextFieldState()
    val age = rememberTextFieldState()
    var gender by remember { mutableStateOf("Male") }
    val location = rememberTextFieldState()
    val description = rememberTextFieldState()
    val additionalInfo = rememberTextFieldState()
    val postedBy = rememberTextFieldState()
    var photo by remember { mutableStateOf<ByteArray?>(null) }
    val pickPhoto = rememberPhotoPicker { photo = it }

    BarkDialog(showDialog, "Create Adoption Listing", onSave = { println("Saved!"); onClosed() }, onDismiss = onClosed){
        Column {
            BarkPhotoField(photo, onPicked = {pickPhoto()})
            CustomizeOutlineTextField(state = petName, label = "Pet Name" )  //Pet Name
            AllSpecies(species, onSelect = {species = it})
            CustomizeOutlineTextField(state = age, label = "Age" )  //Age
            Gender(gender, onSelect = {gender = it})  //Gender Drop Down
            CustomizeOutlineTextField(state = location, label = "Location") //Location
            CustomizeOutlineTextField(state = description, label = "Description", height = 98.dp)  // Description
            CustomizeOutlineTextField(state = additionalInfo, label = "Adoption Information", height = 98.dp)  // Description
            CustomizeOutlineTextField(state = postedBy, label = "Posted By") //Posted By
        }
    }
}

@Composable
fun ReportPet(isFound: Boolean, showDialog: Boolean, onClosed: () -> Unit){
    var species by remember { mutableStateOf("All Species") }
    val petName = rememberTextFieldState()
    var date by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Male") }
    val coloMarking = rememberTextFieldState()
    val description = rememberTextFieldState()
    val latSeen = rememberTextFieldState()
    var photo by remember { mutableStateOf<ByteArray?>(null) }
    val pickPhoto = rememberPhotoPicker { photo = it }
    val isFound = if(isFound) "Found" else "Missing"
    BarkDialog(showDialog, "Report $isFound Pet","Submit Report", onSave = { println("Submit Report!"); onClosed()}, onDismiss = onClosed){
        Column {
            BarkPhotoField(photo, onPicked = {pickPhoto()})
            CustomizeOutlineTextField(state = petName, label = "Pet Name" )
            AllSpecies(species, onSelect = {species = it})
            Gender(gender, onSelect = { gender = it })
            CustomizeOutlineTextField(state = coloMarking, label = "Color and Markings")
            CustomizeOutlineTextField(state = description, label = "Description", height = 98.dp)
            CustomizeOutlineTextField(state = latSeen, label = "Last Seen or Found")
            BarkDateField("Date", date, onDateSelected = {date = it})
        }
    }
}

@Composable
fun BarkPickerField(label: String, value: String, icon: DrawableResource, onClick: () -> Unit) {
    Column {
        Text(label, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        CustomizeOutlineButton(value, onClick, Modifier.fillMaxWidth(), icon = icon)
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun BarkDateField(label: String, date: String, onDateSelected: (String) -> Unit) {
    var show by remember { mutableStateOf(false) }
    val pickerState = rememberDatePickerState()

    Column {
        BarkPickerField(label = label, value = date, icon = AppIcon.heart, onClick = {show = true})
    }

    if (show) {
        DatePickerDialog(
            onDismissRequest = { show = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let {
                        onDateSelected(Instant.fromEpochMilliseconds(it).toString().substringBefore('T'))
                    }
                    show = false
                }) { Text("OK") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }
}

@Composable
fun BarkPhotoField(photo: ByteArray?, onPicked: (ByteArray) -> Unit) {
    val pickPhoto = rememberPhotoPicker(onPicked)
    BarkPickerField(
        label = "Upload photo (optional)",
        value = if (photo == null) "Choose photo" else "Photo selected",
        icon = AppIcon.close,
        onClick =  pickPhoto
    )
}

@Composable
fun CreatePostDialog(showDialog: Boolean, onClosed: () -> Unit) {
    val text = rememberTextFieldState()
    var photo by remember { mutableStateOf<ByteArray?>(null) }

    BarkDialog(showDialog, "Create Post", "Post",
        onSave = onClosed, onDismiss = onClosed) {
        CustomizeOutlineTextField(state = text,
            label = "What would you like to share?", height = 120.dp)
        BarkPhotoField(photo, onPicked = { photo = it})
    }
}

@Composable
fun ReportDetailsDialog(value: String, showDialog: Boolean, onClick: () -> Unit){
    BarkDialog(show = showDialog, title = "Report Details", onDismiss = onClick, onSave = onClick ){
        BarkImage(if(value == "Missing") Res.drawable.milo else Res.drawable.luna)
        Row(Modifier.fillMaxWidth()) {
            PetDetails("Report Type",
                if (value == "Missing") "Missing" else "Found", Modifier.weight(1f))
            PetDetails("Species", "Dog", Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth()) {
            PetDetails("Breed", "Golden Retriever", Modifier.weight(1f))
            PetDetails("Color and Marking", "Gold, Blue Collar", Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth()) {
            PetDetails("Description", "Last Seen Near the Park, Very Friendly and Respond to Sunny", Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth()) {
            PetDetails("Last Seen or Found Location", "Quezon City", Modifier.weight(1f))
            PetDetails("Contact Information", "sunny@gmail.com", Modifier.weight(1f))
        }
    }
}