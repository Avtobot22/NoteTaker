package com.app.notetaker.presentation.viewmodel.notedetails

import com.app.notetaker.presentation.models.NoteItemUi

sealed interface NoteDetailsUiState {
    data object Loading : NoteDetailsUiState
    data class Error(val message: String) : NoteDetailsUiState
    data class Content(val note: NoteItemUi) : NoteDetailsUiState
}