package com.app.notetaker.domain.usecase

import com.app.notetaker.domain.scheduler.AlarmScheduler

class CancelNoteReminderUseCase(
    private val alarmScheduler: AlarmScheduler
) {
    operator fun invoke(noteId: Int) = alarmScheduler.cancel(noteId)
}