package com.app.notetaker.data.repository

import com.app.notetaker.data.database.dao.NoteDao
import com.app.notetaker.data.mappers.toNoteItem
import com.app.notetaker.domain.mappers.toNoteEntity
import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.domain.repository.NoteRepository

class NoteRepositoryImpl(
    private val noteDao: NoteDao
) : NoteRepository {
    override suspend fun getNotes() = noteDao.getAll().map { it.toNoteItem() }

    override suspend fun getNoteById(id: Int) = noteDao.getById(id)?.toNoteItem()

    override suspend fun saveNote(note: NoteItem) = noteDao.insert(note.toNoteEntity())

    override suspend fun deleteNote(noteId: Int) = noteDao.deleteById(noteId)

    override suspend fun setNotePassword(noteId: Int, password: String?) {
        val note = noteDao.getById(noteId)
        note?.let {
            val updatedNote = note.copy(password = password)
            noteDao.update(updatedNote)
        }
    }

    override suspend fun getNotePassword(noteId: Int) = noteDao.getById(noteId)?.password
}