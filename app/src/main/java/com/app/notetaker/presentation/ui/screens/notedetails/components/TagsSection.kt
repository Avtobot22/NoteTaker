package com.app.notetaker.presentation.ui.screens.notedetails.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.app.notetaker.R

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun TagsSection(
    tags: List<String>,
    newTag: String,
    onNewTagChange: (String) -> Unit,
    onAddTag: () -> Unit,
    onRemoveTag: (String) -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val tags = tags.filter { it.isNotBlank() }

    TagsCard(tags, onRemoveTag, newTag, onNewTagChange, onAddTag, keyboardController)
}

@Composable
private fun TagsCard(
    tags: List<String>,
    onRemoveTag: (String) -> Unit,
    newTag: String,
    onNewTagChange: (String) -> Unit,
    onAddTag: () -> Unit,
    keyboardController: SoftwareKeyboardController?
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
        border = BorderStroke(
            2.dp,
            MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f)
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            TagsRow(tags, onRemoveTag)

            if (tags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(5.dp))
            }

            TagField(newTag, onNewTagChange, onAddTag, keyboardController)
        }
    }
}

@Composable
private fun TagsRow(
    tags: List<String>,
    onRemoveTag: (String) -> Unit
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            InputChip(
                selected = false,
                onClick = {},
                label = { Text(tag) },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.remove_tag),
                        modifier = Modifier
                            .size(18.dp)
                            .clickable { onRemoveTag(tag) }
                    )
                },
                shape = RoundedCornerShape(16.dp),
                colors = InputChipDefaults.inputChipColors(
                    containerColor = MaterialTheme
                        .colorScheme.primaryContainer,
                    labelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    trailingIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            )
        }
    }
}

@Composable
private fun TagField(
    newTag: String,
    onNewTagChange: (String) -> Unit,
    onAddTag: () -> Unit,
    keyboardController: SoftwareKeyboardController?
) {
    TextField(
        value = newTag,
        onValueChange = onNewTagChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(stringResource(R.string.add_a_tag)) },
        trailingIcon = {
            IconButton(onClick = {
                onAddTag()
                keyboardController?.hide()
            }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.add_tag)
                )
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = {
            onAddTag()
            keyboardController?.hide()
        }),
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}