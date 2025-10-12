package com.app.notetaker.domain.usecase

class DeleteNotePasswordUseCase(private val setNotePasswordUseCase: SetNotePasswordUseCase) {
    suspend operator fun invoke(noteId: Int) = setNotePasswordUseCase(noteId, null)
}