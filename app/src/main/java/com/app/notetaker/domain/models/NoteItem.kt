package com.app.notetaker.domain.models

import java.util.Date

data class NoteItem(
    val id: Long,
    val title: String,
    val content: String,
    val createdAt: Date,
)
