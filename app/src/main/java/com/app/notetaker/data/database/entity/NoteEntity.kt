package com.app.notetaker.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val noteStatus: Boolean,
    val tags: List<String>,
    val title: String,
    val content: String,
    val reminderTime: Long?,
    val imageUris: List<String>,
    val createdAt: Long,
    val password: String?
)