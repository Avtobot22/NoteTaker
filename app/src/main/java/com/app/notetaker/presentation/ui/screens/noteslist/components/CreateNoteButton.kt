package com.app.notetaker.presentation.ui.screens.noteslist.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.app.notetaker.R
import com.app.notetaker.presentation.ui.components.CustomFloatingActionButton

@Composable
fun CreateNoteButton(onCreateNoteClick: () -> Unit) {
    CustomFloatingActionButton(
        onClick = onCreateNoteClick,
        icon = Icons.Default.Add,
        contentDescription = stringResource(R.string.create_note)
    )
}
