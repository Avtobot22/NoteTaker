package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class GetNotesUseCase(
    private val noteRepository: NoteRepository,
    private val dispatcher: CoroutineDispatcher,
) {
    suspend operator fun invoke() = withContext(dispatcher) { noteRepository.getNotes() }
}