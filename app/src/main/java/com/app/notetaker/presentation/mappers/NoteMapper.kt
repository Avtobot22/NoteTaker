package com.app.notetaker.presentation.mappers

import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.presentation.models.NoteItemUi

fun NoteItemUi.toDomainModel() = NoteItem(
    id = this.id,
    noteStatus = this.noteStatus,
    tags = this.tags,
    title = this.title,
    content = this.content,
    reminderTime = this.reminderTime,
    imageUris = this.imageUris,
    createdAt = this.createdAt,
    password = this.password
)