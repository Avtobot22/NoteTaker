package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.models.NoteItem

sealed class NoteByIdResult {
    data class Success(val note: NoteItem) : NoteByIdResult()
    object NotFound : NoteByIdResult()
}