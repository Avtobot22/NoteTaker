package com.app.notetaker.data.mappers

import com.app.notetaker.data.database.entity.NoteEntity
import com.app.notetaker.domain.models.NoteItem

fun NoteItem.toNoteEntity() = NoteEntity(
    id = this.id,
    title = this.title,
    content = this.content,
    createdAt = this.createdAt.time
)