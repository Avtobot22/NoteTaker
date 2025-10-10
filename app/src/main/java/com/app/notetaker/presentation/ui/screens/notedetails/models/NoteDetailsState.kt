package com.app.notetaker.presentation.ui.screens.notedetails.models

import com.app.notetaker.presentation.models.NoteItemUi

data class NoteDetailsState(
    val note: NoteItemUi,
    val newTag: String,
)
