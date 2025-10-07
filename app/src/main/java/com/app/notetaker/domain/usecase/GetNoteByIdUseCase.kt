package com.app.notetaker.domain.usecase

import com.app.notetaker.data.repository.Repository

class GetNoteByIdUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(id: Long): NoteByIdResult {
        val note = repository.getNoteById(id)
        return if (note != null) {
            NoteByIdResult.Success(note)
        } else {
            NoteByIdResult.NotFound
        }
    }
}