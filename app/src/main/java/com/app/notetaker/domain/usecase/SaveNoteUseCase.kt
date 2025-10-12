package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import com.app.notetaker.domain.models.NoteItem

class SaveNoteUseCase(private val noteRepository: NoteRepository) {
    suspend operator fun invoke(note: NoteItem) = noteRepository.saveNote(note)
}