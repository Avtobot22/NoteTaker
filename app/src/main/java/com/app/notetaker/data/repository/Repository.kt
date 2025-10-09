package com.app.notetaker.data.repository

import com.app.notetaker.domain.models.NoteItem

interface Repository {
    suspend fun getNotes(): List<NoteItem>
    suspend fun getNoteById(id: Int): NoteItem?
    suspend fun saveNote(note: NoteItem)
    suspend fun deleteNote(noteId: Int)
}