package com.app.notetaker.domain.repository

import com.app.notetaker.domain.models.NoteItem

interface NoteRepository {
    suspend fun getNotes(): List<NoteItem>
    suspend fun getNoteById(id: Int): NoteItem?
    suspend fun saveNote(note: NoteItem)
    suspend fun deleteNote(noteId: Int)
    suspend fun setNotePassword(noteId: Int, password: String?)
    suspend fun getNotePassword(noteId: Int): String?
}