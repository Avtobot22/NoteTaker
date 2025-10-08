package com.app.notetaker.data.repository

sealed interface NoteResult {
    data object Success : NoteResult
    data class Error(val message: String): NoteResult
}