package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.scheduler.AlarmScheduler
import com.app.notetaker.domain.models.NoteItem
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class ScheduleNoteReminderUseCase(
    private val alarmScheduler: AlarmScheduler, private val dispatcher: CoroutineDispatcher,
) {
    suspend operator fun invoke(note: NoteItem) = withContext(dispatcher) {
        note.reminderTime?.let {
            alarmScheduler.schedule(note)
        }
    }
}