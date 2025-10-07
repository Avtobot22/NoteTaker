package com.app.notetaker.presentation.models

import java.util.Date

data class NoteItemUi(
    val id: Long,
    val title: String,
    val content: String,
    val createdAt: Date
)
