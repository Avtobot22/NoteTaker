package com.app.notetaker.domain.models

import java.util.Date

data class NoteItem(
    val id: Int,
    val noteStatus: NoteStatus,
    val tags: List<String>,
    val title: String,
    val content: String,
    val reminderTime: Long?,
    val imageUris: List<String>,
    val createdAt: Date,
    val password: String?
)
