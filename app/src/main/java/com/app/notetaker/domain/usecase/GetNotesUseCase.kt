package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository

class GetNotesUseCase(private val noteRepository: NoteRepository) {
    suspend operator fun invoke() = noteRepository.getNotes()
}