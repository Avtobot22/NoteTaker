package com.app.notetaker.domain.usecase

import com.app.notetaker.data.scheduler.AlarmScheduler
import com.app.notetaker.domain.models.NoteItem

class ScheduleNoteReminderUseCase(
    private val alarmScheduler: AlarmScheduler
) {
    operator fun invoke(note: NoteItem) {
        note.reminderTime?.let {
            alarmScheduler.schedule(note)
        }
    }
}