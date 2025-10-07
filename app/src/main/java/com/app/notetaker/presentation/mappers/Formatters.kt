package com.app.notetaker.presentation.mappers

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun dateFormatter(date: Date): String {
    val formatter = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
    return formatter.format(date)
}