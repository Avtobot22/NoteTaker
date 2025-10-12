package com.app.notetaker.presentation.models

import com.app.notetaker.domain.models.NoteStatus
import java.util.Date

data class NoteItemUi(
    val id: Int,
    val noteStatus: NoteStatus,
    val tags: List<String>,
    val title: String,
    val content: String,
    val reminderTime: Long?,
    val imageUris: List<String>,
    val createdAt: Date,
    val password: String?,
    val hasPassword: Boolean
)