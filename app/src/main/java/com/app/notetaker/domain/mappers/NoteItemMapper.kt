package com.app.notetaker.domain.mappers

import com.app.notetaker.data.database.entity.NoteEntity
import com.app.notetaker.data.mappers.noteStatusFormatter
import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.presentation.models.NoteItemUi

fun NoteItem.toUiModel() = NoteItemUi(
    id = this.id,
    noteStatus = this.noteStatus,
    tags = this.tags,
    title = this.title,
    content = this.content,
    reminderTime = this.reminderTime,
    imageUris = this.imageUris,
    createdAt = this.createdAt,
    password = this.password,
    hasPassword = !this.password.isNullOrBlank()
)

fun NoteItem.toNoteEntity() = NoteEntity(
    id = this.id,
    noteStatus = noteStatusFormatter(this.noteStatus),
    tags = this.tags,
    title = this.title,
    content = this.content,
    reminderTime = this.reminderTime,
    imageUris = this.imageUris,
    createdAt = this.createdAt.time,
    password = this.password
)