package com.app.notetaker.domain.usecase

import com.app.notetaker.data.repository.NoteRepository

class GetNoteByIdUseCase(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(id: Int): NoteResult {
        val note = noteRepository.getNoteById(id)
        return if (note != null) {
            NoteResult.Success(note)
        } else {
            NoteResult.NotFound
        }
    }
}