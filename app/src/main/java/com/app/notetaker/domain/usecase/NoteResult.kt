package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.models.NoteItem

sealed interface NoteResult {
    data class Success(val note: NoteItem) : NoteResult
    object NotFound : NoteResult
}