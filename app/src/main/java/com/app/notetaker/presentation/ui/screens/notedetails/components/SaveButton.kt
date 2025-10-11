package com.app.notetaker.presentation.ui.screens.notedetails.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.app.notetaker.R
import com.app.notetaker.presentation.ui.components.CustomFloatingActionButton

@Composable
fun SaveNoteButton(onSaveNoteClick: () -> Unit) {
    CustomFloatingActionButton(
        onClick = onSaveNoteClick,
        icon = Icons.Default.Done,
        contentDescription = stringResource(R.string.save),
        text = stringResource(R.string.save)
    )
}
