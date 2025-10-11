package com.app.notetaker.presentation.ui.screens.noteslist.models

import androidx.compose.runtime.Immutable
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.ui.screens.noteslist.components.SortCriteria

@Immutable
data class NoteListContentState(
    val noteItemsUiModel: List<NoteItemUi>,
    val searchQuery: String,
    val allTags: List<String>,
    val selectedTags: Set<String>,
    val sortCriteria: SortCriteria
)