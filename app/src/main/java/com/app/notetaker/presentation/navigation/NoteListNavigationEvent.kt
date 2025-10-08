package com.app.notetaker.presentation.navigation

sealed class NoteListNavigationEvent {
    data class NavigateToNoteDetails(val noteId: Int) : NoteListNavigationEvent()
}