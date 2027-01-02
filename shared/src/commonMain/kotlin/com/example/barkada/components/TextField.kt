package com.example.barkada.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.barkada.components.dialog.BarkDateField
import com.example.barkada.components.dialog.BarkPhotoField
import javax.swing.text.GapContent

@Composable
fun CustomizeOutlineTextField(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    label: String,
    height: Dp = 48.dp,
) {
    Column(modifier) {
        val tall = height > 48.dp
        Text(label, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        BasicTextField(
            state = state,
            textStyle = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.fillMaxWidth()
                .height(height)
                .background(MaterialTheme.colorScheme.background, RoundedCornerShape(12.dp))
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp)),
            decorator = { innerTextField ->          // was decorationBox
                Box(Modifier.padding(horizontal = 14.dp, vertical = 4.dp), contentAlignment = if (tall) Alignment.TopStart else Alignment.CenterStart) {
                    innerTextField()
                }
            }
        )
    }
}

@Composable
fun BarkDropdown(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }   // is the menu open?

    Column(modifier) {
        Text(label, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Box {
            Row(
                Modifier.fillMaxWidth()
                    .height(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                    .clickable { expanded = true }
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(selected, Modifier.weight(1f))
                Text("▾")
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onSelect(option)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AllSpeciesDropDown(){
    var selected by remember { mutableStateOf("All Species") }
    BarkDropdown("Species", listOf("All Species", "Dog", "Cat"), selected, onSelect = {selected = it})
}
@Composable
fun GenderDropDown(){
    var selected by remember { mutableStateOf("Male") }
    BarkDropdown("Gender", listOf("Male", "Female"), selected, onSelect ={selected = it})
}

@Composable
fun AdditionalInformationDescription(label: String){
    val state = rememberTextFieldState()
    CustomizeOutlineTextField(state = state, label =  label, height = 98.dp)
}

@Composable
fun Photo(){
    var photo by remember { mutableStateOf<ByteArray?>(null) }
    BarkPhotoField(photo, onPicked = {photo = it})
}

@Composable
fun Date(label: String){
    var date by remember { mutableStateOf("") }
    BarkDateField(label, date ,onDateSelected = { date = it })
}

@Composable
fun DialogTextField(label: String){
    val state = TextFieldState()
    CustomizeOutlineTextField(label = label, state = state)
}