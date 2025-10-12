package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class DeleteNoteUseCase(
    private val noteRepository: NoteRepository,
    private val cancelNoteReminderUseCase: CancelNoteReminderUseCase,
    private val dispatcher: CoroutineDispatcher,
) {
    suspend operator fun invoke(noteId: Int) = withContext(dispatcher) {
        noteRepository.deleteNote(noteId)
        cancelNoteReminderUseCase(noteId)
    }
}