package com.app.notetaker.data.mappers

import com.app.notetaker.domain.models.NoteStatus

fun noteStatusFormatter(status: Boolean): NoteStatus {
    return if (status) NoteStatus.DRAFT else NoteStatus.ACTIVE
}

fun noteStatusFormatter(status: NoteStatus): Boolean {
    return when (status) {
        NoteStatus.DRAFT -> true
        NoteStatus.ACTIVE -> false
    }
}