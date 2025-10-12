package com.app.notetaker.data.mappers

import com.app.notetaker.data.database.entity.NoteEntity
import com.app.notetaker.domain.models.NoteItem
import java.util.Date


fun NoteEntity.toNoteItem() = NoteItem(
    id = this.id,
    noteStatus = noteStatusFormatter(this.noteStatus),
    tags = this.tags,
    title = this.title,
    content = this.content,
    reminderTime = this.reminderTime,
    imageUris = this.imageUris,
    createdAt = Date(this.createdAt),
    password = this.password
)