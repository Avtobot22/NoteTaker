package com.app.notetaker.domain.usecase

import com.app.notetaker.data.repository.Repository
import com.app.notetaker.domain.mappers.createId
import com.app.notetaker.domain.models.NoteItem
import java.util.Date

class CreateNoteUseCase(private val repository: Repository) {
    suspend operator fun invoke(): NoteResult {
        val newNote = NoteItem(
            id = createId(Date()),
            title = "",
            content = "",
            createdAt = Date()
        )
        if (repository.saveNote(newNote) is NoteResult.NotFound) {
            return NoteResult.NotFound
        }
        return NoteResult.Success(newNote)
    }
}