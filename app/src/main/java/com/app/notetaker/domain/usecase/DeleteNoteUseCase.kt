package com.app.notetaker.domain.usecase

import com.app.notetaker.data.repository.Repository

class DeleteNoteUseCase(private val repository: Repository) {
    suspend operator fun invoke(noteId: Int) {
        repository.deleteNote(noteId)
    }
}