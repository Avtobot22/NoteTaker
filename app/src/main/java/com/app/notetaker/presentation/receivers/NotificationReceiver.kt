package com.app.notetaker.presentation.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.app.notetaker.core.NotificationConstants.EXTRA_NOTE_CONTENT
import com.app.notetaker.core.NotificationConstants.EXTRA_NOTE_ID
import com.app.notetaker.core.NotificationConstants.EXTRA_NOTE_TITLE

class NotificationReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        intent.run {
            val noteId = getIntExtra(EXTRA_NOTE_ID, -1)
            val noteTitle = getStringExtra(EXTRA_NOTE_TITLE) ?: "Напоминание"
            val noteContent =
                getStringExtra(EXTRA_NOTE_CONTENT) ?: "Пора посмотреть на свою заметку!"
            if (noteId != -1) {
                NotificationHelper.showNotification(
                    context = context,
                    noteId = noteId,
                    title = noteTitle,
                    content = noteContent
                )
            }
        }
    }
}