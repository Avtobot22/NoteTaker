package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository

class SetNotePasswordUseCase(private val noteRepository: NoteRepository) {
    suspend operator fun invoke(noteId: Int, password: String?) =
        noteRepository.setNotePassword(noteId, password)
}