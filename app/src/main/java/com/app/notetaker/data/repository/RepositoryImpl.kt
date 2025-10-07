package com.app.notetaker.data.repository

import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.data.mocks.mockNotes

class RepositoryImpl(
    // private val noteDao: NoteDao
): Repository {
     override suspend fun getNotes(): List<NoteItem> {
         return mockNotes
//         return noteDao.getAll().map { it.toNoteItem() }
     }

    override suspend fun getNoteById(id: Long): NoteItem? {
        return mockNotes.firstOrNull { it.id == id }
//        return noteDao.getById(id)?.toNoteItem()
    }

    override suspend fun saveNote(note: NoteItem) {
        // noteDao.insert(note.toNoteEntity())
    }
}