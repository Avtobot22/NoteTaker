package com.app.notetaker.presentation.viewmodel.notelist

import com.app.notetaker.presentation.models.NoteItemUi

sealed interface NoteListUiState {
    data object Loading : NoteListUiState

    data class Error(val message: String) : NoteListUiState

    data class Content(val notes: List<NoteItemUi>) : NoteListUiState

    data object Empty : NoteListUiState
}