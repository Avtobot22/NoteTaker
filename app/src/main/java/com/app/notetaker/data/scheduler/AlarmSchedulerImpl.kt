package com.app.notetaker.data.scheduler

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.app.notetaker.core.NotificationConstants.EXTRA_NOTE_CONTENT
import com.app.notetaker.core.NotificationConstants.EXTRA_NOTE_ID
import com.app.notetaker.core.NotificationConstants.EXTRA_NOTE_TITLE
import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.domain.scheduler.AlarmScheduler
import com.app.notetaker.presentation.receivers.NotificationReceiver


class AlarmSchedulerImpl(
    private val context: Context
) : AlarmScheduler {
    private val alarmManager = context.getSystemService(AlarmManager::class.java)

    override suspend fun schedule(note: NoteItem) {
        val reminderTime = note.reminderTime
        reminderTime?.let {
            val intent = Intent(context, NotificationReceiver::class.java).apply {
                putExtra(EXTRA_NOTE_ID, note.id)
                putExtra(EXTRA_NOTE_TITLE, note.title)
                putExtra(EXTRA_NOTE_CONTENT, note.content)
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                note.id,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                        PendingIntent.FLAG_IMMUTABLE
            )

            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                reminderTime,
                pendingIntent
            )
        }
    }

    override suspend fun cancel(noteId: Int) {
        val intent = Intent(context, NotificationReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            noteId,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }
}