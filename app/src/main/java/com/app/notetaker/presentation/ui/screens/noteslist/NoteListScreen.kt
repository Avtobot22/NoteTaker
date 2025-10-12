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
import com.app.notetaker.presentation.ui.screens.noteslist.components.CreateNoteButton
import com.app.notetaker.presentation.ui.screens.noteslist.components.EmptyNotesMessage
import com.app.notetaker.presentation.ui.screens.noteslist.components.FilterAndSortPanel
import com.app.notetaker.presentation.ui.screens.noteslist.components.SearchBar
import com.app.notetaker.presentation.ui.screens.noteslist.components.SetPasswordDialog
import com.app.notetaker.presentation.ui.screens.noteslist.components.SortCriteria
import com.app.notetaker.presentation.ui.screens.noteslist.components.SwipeToDismissNoteItem
import com.app.notetaker.presentation.ui.screens.noteslist.components.VerifyAndRemovePasswordDialog
import com.app.notetaker.presentation.ui.screens.noteslist.components.VerifyPasswordDialog
import com.app.notetaker.presentation.ui.screens.noteslist.models.NoteListContentActions
import com.app.notetaker.presentation.ui.screens.noteslist.models.NoteListContentState
import com.app.notetaker.presentation.ui.screens.noteslist.viewmodel.NoteDialogState
import com.app.notetaker.presentation.ui.screens.noteslist.viewmodel.NoteListUiState
import com.app.notetaker.presentation.ui.screens.noteslist.viewmodel.NoteListViewModel


@Composable
fun NoteListScreen(
    noteListViewModel: NoteListViewModel,
    onNoteClick: (Int) -> Unit
) {
    val dialogState by noteListViewModel.noteDialogState.observeAsState(NoteDialogState.Hidden)

    when (val state = dialogState) {
        is NoteDialogState.SetPassword ->
            SetPasswordDialog(
                onConfirm = noteListViewModel::setNotePassword,
                onDismiss = noteListViewModel::onDismissNoteDialog
            )

        is NoteDialogState.VerifyAndRemovePassword ->
            VerifyAndRemovePasswordDialog(
                onConfirm = noteListViewModel::verifyAndRemovePassword,
                onDismiss = noteListViewModel::onDismissNoteDialog,
                isError = state.isError
            )

        is NoteDialogState.VerifyPasswordToOpen ->
            VerifyPasswordDialog(
                onConfirm = noteListViewModel::verifyPasswordAndOpen,
                onDismiss = noteListViewModel::onDismissNoteDialog,
                isError = state.isError
            )

        else -> {
            // No dialog to show
        }

    }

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
                onNoteClick = noteListViewModel::onNoteClicked,
                onCreateNoteClick = noteListViewModel::onCreateNoteClick,
                onDeleteNote = noteListViewModel::deleteNote,
                onTagSelected = noteListViewModel::onTagSelected,
                onSortChanged = noteListViewModel::onSortChanged,
                onClearFilters = noteListViewModel::clearFilters,
                onNoteLongPress = noteListViewModel::onNoteLongPress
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
                    onNoteClick = actions.onNoteClick,
                    onNoteLongPress = actions.onNoteLongPress
                )
            }
        }
    }

    CreateNoteButton(onCreateNoteClick = actions.onCreateNoteClick)
}
