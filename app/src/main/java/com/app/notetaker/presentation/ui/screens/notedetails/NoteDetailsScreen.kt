package com.app.notetaker.presentation.ui.screens.notedetails

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.notetaker.presentation.ui.components.ErrorMessage
import com.app.notetaker.presentation.ui.components.FullScreenProgressIndicator
import com.app.notetaker.presentation.ui.screens.notedetails.components.*
import com.app.notetaker.presentation.ui.screens.notedetails.models.NoteDetailsActions
import com.app.notetaker.presentation.ui.screens.notedetails.models.NoteDetailsState
import com.app.notetaker.presentation.ui.screens.noteslist.components.ImageAttachmentSection
import com.app.notetaker.presentation.ui.screens.notedetails.viewmodel.NoteDetailsUiState
import com.app.notetaker.presentation.ui.screens.notedetails.viewmodel.NoteDetailsViewModel

@Composable
fun NoteDetailsScreen(
    noteDetailsViewModel: NoteDetailsViewModel,
    noteId: Int,
    onNavigateBack: () -> Unit,
    setOnNavigationUpAction: (() -> Unit) -> Unit = {}
) {
    LaunchedEffect(noteId) {
        noteDetailsViewModel.loadNoteById(noteId)
    }

    val backAction: () -> Unit = {
        noteDetailsViewModel.onSaveNoteAsDraft()
        onNavigateBack()
    }

    LaunchedEffect(Unit) {
        setOnNavigationUpAction(backAction)
    }

    BackHandler {
        backAction()
    }

    val noteDetailsUiState by noteDetailsViewModel.noteDetailsUiState.observeAsState(
        NoteDetailsUiState.Loading
    )

    when (val currentState = noteDetailsUiState) {
        is NoteDetailsUiState.Loading -> {
            FullScreenProgressIndicator()
        }

        is NoteDetailsUiState.Error -> {
            ErrorMessage(
                message = currentState.message,
                onRetry = { noteDetailsViewModel.retry(noteId) })
        }

        is NoteDetailsUiState.Content -> {
            val newTag by noteDetailsViewModel.newTag.observeAsState("")
            val state = NoteDetailsState(
                note = currentState.note,
                newTag = newTag
            )
            val actions = NoteDetailsActions(
                onTitleChange = noteDetailsViewModel::onTitleChange,
                onContentChange = noteDetailsViewModel::onContentChange,
                onSaveNoteClick = {
                    noteDetailsViewModel.onSaveNote()
                    onNavigateBack()
                },
                onNewTagChange = noteDetailsViewModel::onNewTagChange,
                onAddTag = noteDetailsViewModel::onAddTag,
                onRemoveTag = noteDetailsViewModel::onRemoveTag,
                onAddImage = noteDetailsViewModel::onAddImage,
                onRemoveImage = noteDetailsViewModel::onRemoveImage,
                onSetReminder = noteDetailsViewModel::onSetReminder,
                onClearReminder = noteDetailsViewModel::onClearReminder
            )
            NoteDetailsContent(
                state = state,
                actions = actions
            )
        }
    }
}

@Composable
private fun NoteDetailsContent(
    state: NoteDetailsState,
    actions: NoteDetailsActions,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        TitleCard(state.note, actions.onTitleChange)

        TagsSection(
            tags = state.note.tags,
            newTag = state.newTag,
            onNewTagChange = actions.onNewTagChange,
            onAddTag = actions.onAddTag,
            onRemoveTag = actions.onRemoveTag
        )

        ReminderCard(
            reminderTime = state.note.reminderTime,
            onSetReminder = actions.onSetReminder,
            onClearReminder = actions.onClearReminder
        )

        ImageAttachmentSection(
            imageUris = state.note.imageUris,
            onAddImage = actions.onAddImage,
            onRemoveImage = actions.onRemoveImage
        )

        ContentCard(state.note, actions.onContentChange)
    }
    SaveNoteButton(onSaveNoteClick = actions.onSaveNoteClick)
}
