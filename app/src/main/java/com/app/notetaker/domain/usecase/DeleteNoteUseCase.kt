package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository

class DeleteNoteUseCase(
    private val noteRepository: NoteRepository,
    private val cancelNoteReminderUseCase: CancelNoteReminderUseCase
) {
    suspend operator fun invoke(noteId: Int) {
        noteRepository.deleteNote(noteId)
        cancelNoteReminderUseCase(noteId)
    }
}