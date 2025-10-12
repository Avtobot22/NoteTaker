package com.app.notetaker.presentation.ui.screens.noteslist.models

import androidx.compose.runtime.Immutable
import com.app.notetaker.presentation.ui.screens.noteslist.components.SortCriteria

@Immutable
data class NoteListContentActions(
    val onSearchQueryChange: (String) -> Unit,
    val onNoteClick: (Int) -> Unit,
    val onCreateNoteClick: () -> Unit,
    val onDeleteNote: (Int) -> Unit,
    val onTagSelected: (String) -> Unit,
    val onSortChanged: (SortCriteria) -> Unit,
    val onClearFilters: () -> Unit,
    val onNoteLongPress: (noteId: Int) -> Unit
)
