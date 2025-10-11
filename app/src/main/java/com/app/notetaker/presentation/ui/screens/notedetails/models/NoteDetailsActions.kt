package com.app.notetaker.presentation.ui.screens.notedetails.models

import androidx.compose.runtime.Immutable

@Immutable
data class NoteDetailsActions(
    val onTitleChange: (String) -> Unit,
    val onContentChange: (String) -> Unit,
    val onSaveNoteClick: () -> Unit,
    val onNewTagChange: (String) -> Unit,
    val onAddTag: () -> Unit,
    val onRemoveTag: (String) -> Unit,
    val onAddImage: (String) -> Unit,
    val onRemoveImage: (String) -> Unit,
    val onSetReminder: (Long) -> Unit,
    val onClearReminder: () -> Unit
)
