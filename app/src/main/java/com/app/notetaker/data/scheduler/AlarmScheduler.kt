package com.app.notetaker.data.scheduler

import com.app.notetaker.domain.models.NoteItem

interface AlarmScheduler {
    fun schedule(note: NoteItem)
    fun cancel(noteId: Int)
}