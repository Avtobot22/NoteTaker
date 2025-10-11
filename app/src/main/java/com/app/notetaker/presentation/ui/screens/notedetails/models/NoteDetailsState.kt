package com.app.notetaker.presentation.ui.screens.notedetails.models

import androidx.compose.runtime.Immutable
import com.app.notetaker.presentation.models.NoteItemUi

@Immutable
data class NoteDetailsState(
    val note: NoteItemUi,
    val newTag: String,
)
