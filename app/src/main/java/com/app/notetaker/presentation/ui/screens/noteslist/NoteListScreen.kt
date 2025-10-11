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
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import com.app.notetaker.presentation.ui.components.ErrorMessage
import com.app.notetaker.presentation.ui.components.FullScreenProgressIndicator
import com.app.notetaker.presentation.ui.screens.noteslist.components.*
import com.app.notetaker.presentation.ui.screens.noteslist.models.NoteListContentActions
import com.app.notetaker.presentation.ui.screens.noteslist.models.NoteListContentState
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

    val selectedTags by noteListViewModel.selectedTags.observeAsState(emptySet())
    val sortCriteria by noteListViewModel.sortCriteria.observeAsState(SortCriteria.DateDesc)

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

        is NoteListUiState.Content -> {
            val state = NoteListContentState(
                noteItemsUiModel = currentState.notes,
                searchQuery = searchQuery,
                allTags = currentState.allTags,
                selectedTags = selectedTags,
                sortCriteria = sortCriteria
            )
            val actions = NoteListContentActions(
                onSearchQueryChange = noteListViewModel::onSearchQueryChange,
                onNoteClick = onNoteClick,
                onCreateNoteClick = noteListViewModel::onCreateNoteClick,
                onDeleteNote = noteListViewModel::deleteNote,
                onTagSelected = noteListViewModel::onTagSelected,
                onSortChanged = noteListViewModel::onSortChanged,
                onClearFilters = noteListViewModel::clearFilters
            )
            NoteListContent(
                modifier = Modifier,
                state = state,
                actions = actions
            )
        }

        is NoteListUiState.Empty -> EmptyNotesMessage(
            onCreateNoteClick = { noteListViewModel.onCreateNoteClick() }
        )
    }
}


@Composable
private fun NoteListContent(
    modifier: Modifier,
    state: NoteListContentState,
    actions: NoteListContentActions
) {
    Column(modifier = modifier.fillMaxSize()) {
        SearchBar(
            searchQuery = state.searchQuery,
            onSearchQueryChange = actions.onSearchQueryChange,
            modifier = Modifier.padding(10.dp)
        )

        FilterAndSortPanel(
            allTags = state.allTags,
            selectedTags = state.selectedTags,
            onTagSelected = actions.onTagSelected,
            sortCriteria = state.sortCriteria,
            onSortChanged = actions.onSortChanged,
            onClearFilters = actions.onClearFilters
        )


        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            items(
                items = state.noteItemsUiModel,
                key = { it.id }
            ) { noteItemUi ->
                SwipeToDismissNoteItem(
                    noteItemUi = noteItemUi,
                    onDeleteNote = actions.onDeleteNote,
                    onNoteClick = actions.onNoteClick
                )
            }
        }
    }

    CreateNoteButton(onCreateNoteClick = actions.onCreateNoteClick)
}