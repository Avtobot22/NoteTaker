package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository

class GetNotePasswordUseCase(private val noteRepository: NoteRepository) {
    suspend operator fun invoke(noteId: Int) = noteRepository.getNotePassword(noteId)
}