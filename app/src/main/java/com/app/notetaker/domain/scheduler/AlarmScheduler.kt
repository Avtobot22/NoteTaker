package com.app.notetaker.domain.scheduler

import com.app.notetaker.domain.models.NoteItem

interface AlarmScheduler {
    suspend fun schedule(note: NoteItem)
    suspend fun cancel(noteId: Int)
}