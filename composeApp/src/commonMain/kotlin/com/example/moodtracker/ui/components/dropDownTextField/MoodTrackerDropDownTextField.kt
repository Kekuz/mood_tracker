package com.example.moodtracker.ui.components.dropDownTextField

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodTrackerDropDownTextField(
    modifier: Modifier = Modifier,
    value: String,
    options: List<MoodTrackerDropDownTextOption>,
    onOptionClick: (MoodTrackerDropDownTextOption) -> Unit,
    isError: Boolean = false,
    labelText: String? = null,
) {
    var expanded by remember { mutableStateOf(false) }

    val trailingIconRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(durationMillis = 250)
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier,
    ) {
        OutlinedTextField(
            readOnly = true,
            value = value,
            isError = isError,
            onValueChange = { /*Nothing*/ },
            label = {
                labelText?.let {
                    Text(
                        text = labelText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.outline,
                    )
                }
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.outline,
                    modifier = Modifier.rotate(trailingIconRotation)
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable, true)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = MaterialTheme.colorScheme.background
        ) {
            Column {
                options.forEach { selectionOption ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = selectionOption.title,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        },
                        onClick = {
                            onOptionClick(selectionOption)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    val options = listOf(
        MoodTrackerDropDownTextOption(
            id = "1",
            title = "Вариант 1"
        ),
        MoodTrackerDropDownTextOption(
            id = "2",
            title = "Вариант 2"
        ),
        MoodTrackerDropDownTextOption(
            id = "3",
            title = "Вариант 3"
        ),
        MoodTrackerDropDownTextOption(
            id = "3",
            title = "Вариант 3"
        )
    )
    MoodTrackerTheme {
        Scaffold { innerPadding ->
            var value by remember { mutableStateOf(options[0]) }
            MoodTrackerDropDownTextField(
                value = value.title,
                options = options,
                onOptionClick = { newValue ->
                    value = newValue
                },
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                labelText = "Заголовок"
            )
        }
    }
}
