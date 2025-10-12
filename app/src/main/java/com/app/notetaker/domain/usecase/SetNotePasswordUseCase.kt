package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class SetNotePasswordUseCase(
    private val noteRepository: NoteRepository,
    private val dispatcher: CoroutineDispatcher,
) {
    suspend operator fun invoke(noteId: Int, password: String?) =
        withContext(dispatcher) { noteRepository.setNotePassword(noteId, password) }
}