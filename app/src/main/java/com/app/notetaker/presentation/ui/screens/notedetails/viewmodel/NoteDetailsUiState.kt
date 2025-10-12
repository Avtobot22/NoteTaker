package com.app.notetaker.presentation.ui.screens.notedetails.viewmodel

import com.app.notetaker.presentation.models.NoteItemUi

sealed interface NoteDetailsUiState {
    data object Loading : NoteDetailsUiState
    data class Error(val message: String) : NoteDetailsUiState
    data class Content(val note: NoteItemUi) : NoteDetailsUiState
}