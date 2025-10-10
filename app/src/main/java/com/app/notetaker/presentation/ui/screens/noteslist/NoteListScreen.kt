package com.app.notetaker.presentation.ui.screens.noteslist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import com.app.notetaker.presentation.ui.components.ErrorMessage
import com.app.notetaker.presentation.ui.components.FullScreenProgressIndicator
import com.app.notetaker.presentation.ui.screens.noteslist.components.CreateNoteButton
import com.app.notetaker.presentation.ui.screens.noteslist.components.EmptyNotesMessage
import com.app.notetaker.presentation.ui.screens.noteslist.components.SearchBar
import com.app.notetaker.presentation.ui.screens.noteslist.components.SwipeToDismissNoteItem
import com.app.notetaker.presentation.viewmodel.notelist.NoteListUiState
import com.app.notetaker.presentation.viewmodel.notelist.NoteListViewModel


@Composable
fun NoteListScreen(
    noteListViewModel: NoteListViewModel,
    onNoteClick: (Int) -> Unit
) {
    val noteListUiState by noteListViewModel.noteListUiState.observeAsState(NoteListUiState.Loading)
    val navigationEvent by noteListViewModel.navigationEvent.observeAsState()
    val searchQuery by noteListViewModel.searchQuery.observeAsState("")

    LaunchedEffect(key1 = Unit) {
        noteListViewModel.getNotes()
    }

    LaunchedEffect(navigationEvent) {
        navigationEvent?.let { event ->
            when (event) {
                is NoteListNavigationEvent.NavigateToNoteDetails -> {
                    onNoteClick(event.noteId)
                    noteListViewModel.onNavigationHandled()
                }
            }
        }
    }

    when (val currentState = noteListUiState) {
        is NoteListUiState.Loading -> FullScreenProgressIndicator()
        is NoteListUiState.Error -> ErrorMessage(
            message = currentState.message,
            onRetry = { noteListViewModel.retry() }
        )

        is NoteListUiState.Content -> NoteListContent(
            modifier = Modifier,
            noteItemsUiModel = currentState.notes,
            searchQuery = searchQuery,
            onSearchQueryChange = { query -> noteListViewModel.onSearchQueryChange(query) },
            onNoteClick = onNoteClick,
            onCreateNoteClick = { noteListViewModel.onCreateNoteClick() },
            onDeleteNote = { noteId -> noteListViewModel.deleteNote(noteId) },
        )

        is NoteListUiState.Empty -> EmptyNotesMessage(
            onCreateNoteClick = { noteListViewModel.onCreateNoteClick() }
        )
    }
}


@Composable
private fun NoteListContent(
    modifier: Modifier,
    noteItemsUiModel: List<NoteItemUi>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onNoteClick: (Int) -> Unit,
    onDeleteNote: (Int) -> Unit,
    onCreateNoteClick: () -> Unit
) {
    Column(modifier = modifier.fillMaxSize()) {
        SearchBar(
            searchQuery = searchQuery,
            onSearchQueryChange = onSearchQueryChange,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            items(
                items = noteItemsUiModel,
                key = { it.id }
            ) { noteItemUi ->
                SwipeToDismissNoteItem(
                    noteItemUi = noteItemUi,
                    onDeleteNote = onDeleteNote,
                    onNoteClick = onNoteClick
                )
            }
        }
    }

    CreateNoteButton(onCreateNoteClick = onCreateNoteClick)
}