package com.app.notetaker.data.repository

import com.app.notetaker.data.database.dao.NoteDao
import com.app.notetaker.data.mappers.toNoteEntity
import com.app.notetaker.data.mappers.toNoteItem
import com.app.notetaker.domain.models.NoteItem

class RepositoryImpl(
    private val noteDao: NoteDao
) : Repository {
    override suspend fun getNotes(): List<NoteItem> {
        return noteDao.getAll().map { it.toNoteItem() }
    }

    override suspend fun getNoteById(id: Int): NoteItem? {
        return noteDao.getById(id)?.toNoteItem()
    }

    override suspend fun saveNote(note: NoteItem): NoteResult {
        return try {
            noteDao.insert(note.toNoteEntity())
            NoteResult.Success
        } catch (e: Exception) {
            NoteResult.Error("Ошибка сохранения заметки: ${e.message}")
        }
    }
}