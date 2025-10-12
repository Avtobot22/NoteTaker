package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class GetNoteByIdUseCase(
    private val noteRepository: NoteRepository,
    private val dispatcher: CoroutineDispatcher,
) {
    suspend operator fun invoke(id: Int) = withContext(dispatcher) {
        val note = noteRepository.getNoteById(id)
        if (note != null) {
            NoteResult.Success(note)
        } else {
            NoteResult.NotFound
        }
    }
}