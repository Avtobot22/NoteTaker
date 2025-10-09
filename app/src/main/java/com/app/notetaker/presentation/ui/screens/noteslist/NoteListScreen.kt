package com.app.notetaker.presentation.ui.screens.noteslist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.app.notetaker.R
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import com.app.notetaker.presentation.ui.components.ErrorMessage
import com.app.notetaker.presentation.ui.components.FullScreenProgressIndicator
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

@Composable
private fun SwipeToDismissNoteItem(
    noteItemUi: NoteItemUi,
    onDeleteNote: (Int) -> Unit,
    onNoteClick: (Int) -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState()

    LaunchedEffect(dismissState.currentValue) {
        if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
            onDeleteNote(noteItemUi.id)
        }
    }

    SwipeToDismissBox(
        state = dismissState,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            val color = when (dismissState.dismissDirection) {
                SwipeToDismissBoxValue.EndToStart -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surface
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color)
                    .padding(horizontal = 24.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = stringResource(R.string.delete),
                        tint = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    ) {
        NoteItemCard(noteItemUi = noteItemUi, onNoteClick = onNoteClick)
    }
}


@Composable
private fun CreateNoteButton(onCreateNoteClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomEnd
    ) {
        FloatingActionButton(
            onClick = onCreateNoteClick,
            modifier = Modifier.padding(bottom = 15.dp, end = 16.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 6.dp,
                pressedElevation = 12.dp
            )
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = stringResource(R.string.create_note),
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
private fun EmptyNotesMessage(onCreateNoteClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Нет заметок",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Создайте заметку для просмотра",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
            )
        }
    }
    CreateNoteButton(onCreateNoteClick = onCreateNoteClick)
}

@Composable
private fun SearchBar(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChange,
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        placeholder = { Text("Поиск заметок...") },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Поиск"
            )
        },
        trailingIcon = {
            if (searchQuery.isNotEmpty()) {
                IconButton(onClick = { onSearchQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Очистить"
                    )
                }
            }
        },
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors()
    )
}
