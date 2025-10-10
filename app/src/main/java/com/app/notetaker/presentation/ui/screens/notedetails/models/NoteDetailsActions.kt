package com.app.notetaker.presentation.ui.screens.notedetails.models

data class NoteDetailsActions(
    val onTitleChange: (String) -> Unit,
    val onContentChange: (String) -> Unit,
    val onSaveNoteClick: () -> Unit,
    val onNewTagChange: (String) -> Unit,
    val onAddTag: () -> Unit,
    val onRemoveTag: (String) -> Unit
)
