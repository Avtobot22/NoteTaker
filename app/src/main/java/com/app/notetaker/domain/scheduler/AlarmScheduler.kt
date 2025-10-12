package com.app.notetaker.domain.scheduler

import com.app.notetaker.domain.models.NoteItem

interface AlarmScheduler {
    fun schedule(note: NoteItem)
    fun cancel(noteId: Int)
}