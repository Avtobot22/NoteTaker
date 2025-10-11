package com.app.notetaker.domain.usecase

import com.app.notetaker.data.repository.NoteRepository
import com.app.notetaker.domain.models.NoteItem

class SaveNoteUseCase(private val noteRepository: NoteRepository) {
    suspend operator fun invoke(note: NoteItem) {
        noteRepository.saveNote(note)
    }
}