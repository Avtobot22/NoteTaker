package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import com.app.notetaker.domain.models.NoteItem
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class SaveNoteUseCase(
    private val noteRepository: NoteRepository,
    private val dispatcher: CoroutineDispatcher,
) {
    suspend operator fun invoke(note: NoteItem) =
        withContext(dispatcher) { noteRepository.saveNote(note) }
}