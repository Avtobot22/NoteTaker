package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.repository.NoteRepository
import com.app.notetaker.domain.mappers.createId
import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.domain.models.NoteStatus
import java.util.Date

class CreateNoteUseCase(private val noteRepository: NoteRepository) {
    suspend operator fun invoke(): NoteItem {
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
        return newNote
    }
}