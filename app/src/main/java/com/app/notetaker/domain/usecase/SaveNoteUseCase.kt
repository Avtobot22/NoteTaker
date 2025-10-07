package com.app.notetaker.domain.usecase

import com.app.notetaker.data.repository.Repository
import com.app.notetaker.domain.models.NoteItem

class SaveNoteUseCase(private val repository: Repository) {
    suspend operator fun invoke(note: NoteItem) {
        repository.saveNote(note)
    }
}