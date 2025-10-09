package com.app.notetaker.presentation.mappers

import com.app.notetaker.domain.models.NoteStatus
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun dateFormatter(date: Date): String {
    val formatter = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
    return formatter.format(date)
}

fun noteStatusFormatter(status: NoteStatus): String {
    return when (status) {
        NoteStatus.ACTIVE -> ""
        NoteStatus.DRAFT -> "Черновик"
    }
}