package com.app.notetaker.presentation.ui.screens.noteslist.viewmodel

sealed class NoteDialogState {
    object Hidden : NoteDialogState()
    data class SetPassword(val noteId: Int) : NoteDialogState()
    data class VerifyAndRemovePassword(val noteId: Int, val isError: Boolean = false) :
        NoteDialogState()

    data class VerifyPasswordToOpen(val noteId: Int, val isError: Boolean = false) :
        NoteDialogState()
}