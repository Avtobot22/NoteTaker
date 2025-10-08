package com.app.notetaker.presentation.ui.screens.noteslist

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.app.notetaker.R
import com.app.notetaker.presentation.components.ErrorMessage
import com.app.notetaker.presentation.components.FullScreenProgressIndicator
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import com.app.notetaker.presentation.viewmodel.notelist.NoteListUiState
import com.app.notetaker.presentation.viewmodel.notelist.NoteListViewModel


@Composable
fun NoteListScreen(
    noteListViewModel: NoteListViewModel,
    onNoteClick: (Int) -> Unit
) {
    val noteListUiState by noteListViewModel.noteListUiState.observeAsState(NoteListUiState.Loading)
    val navigationEvent by noteListViewModel.navigationEvent.observeAsState()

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
            onNoteClick = onNoteClick,
            onCreateNoteClick = { noteListViewModel.onCreateNoteClick() }
        )
    }
}


@Composable
private fun NoteListContent(
    modifier: Modifier,
    noteItemsUiModel: List<NoteItemUi>,
    onNoteClick: (Int) -> Unit,
    onCreateNoteClick: () -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        items(noteItemsUiModel) { noteItemsUiModel ->
            NoteItemCard(noteItemUi = noteItemsUiModel, onNoteClick = onNoteClick)

        }
    }

    CreateNoteButton(onCreateNoteClick = onCreateNoteClick)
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
