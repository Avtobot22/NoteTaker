package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import com.app.notetaker.domain.mappers.createId
import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.domain.models.NoteStatus
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import java.util.Date

class CreateNoteUseCase(
    private val noteRepository: NoteRepository,
    private val dispatcher: CoroutineDispatcher,
) {
    suspend operator fun invoke() = withContext(dispatcher) {
        val newNote = NoteItem(
            id = createId(Date()),
            noteStatus = NoteStatus.ACTIVE,
            tags = emptyList(),
            title = "",
            content = "",
            reminderTime = null,
            imageUris = emptyList(),
            createdAt = Date(),
            password = null
        )
        noteRepository.saveNote(newNote)
        newNote
    }
}