package com.app.notetaker.presentation.ui.screens.noteslist.viewmodel

import com.app.notetaker.presentation.models.NoteItemUi

sealed interface NoteListUiState {
    data object Loading : NoteListUiState

    data class Error(val message: String) : NoteListUiState

    data class Content(val notes: List<NoteItemUi>, val allTags: List<String> = emptyList()) :
        NoteListUiState

    data object Empty : NoteListUiState
}