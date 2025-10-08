package com.app.notetaker.presentation.ui.screens.notedetails

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.notetaker.R
import com.app.notetaker.presentation.components.ErrorMessage
import com.app.notetaker.presentation.components.FullScreenProgressIndicator
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.viewmodel.notedetails.NoteDetailsUiState
import com.app.notetaker.presentation.viewmodel.notedetails.NoteDetailsViewModel

@Composable
fun NoteDetailsScreen(
    noteDetailsViewModel: NoteDetailsViewModel,
    noteId: Int
) {
    LaunchedEffect(noteId) {
        noteDetailsViewModel.loadNoteById(noteId)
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
            NoteDetailsContent(
                noteItemUi = currentState.note,
                onTitleChange = { title -> noteDetailsViewModel.onTitleChange(title) },
                onContentChange = { content -> noteDetailsViewModel.onContentChange(content) }
            )
        }
    }
}

@Composable
private fun NoteDetailsContent(
    modifier: Modifier = Modifier,
    noteItemUi: NoteItemUi,
    onTitleChange: (String) -> Unit,
    onContentChange: (String) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Title(noteItemUi, onTitleChange)

        Content(noteItemUi, onContentChange)
    }
    SaveNoteButton(onSaveNoteClick = { TODO("Not implemented") })
}


@Composable
private fun Title(
    noteItemUi: NoteItemUi,
    onTitleChange: (String) -> Unit
) {
    TitleText()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = 2.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        )
    ) {
        TitleField(noteItemUi, onTitleChange)
    }
}

@Composable
private fun ColumnScope.Content(
    noteItemUi: NoteItemUi,
    onContentChange: (String) -> Unit
) {
    ContentText()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = 2.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        )
    ) {
        ContentField(noteItemUi, onContentChange)
    }
}

@Composable
private fun TitleText() {
    Text(
        text = stringResource(R.string.title_note),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
    )
}

@Composable
private fun TitleField(
    noteItemUi: NoteItemUi,
    onTitleChange: (String) -> Unit
) {
    TextField(
        value = noteItemUi.title,
        onValueChange = onTitleChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        placeholder = {
            Text(
                stringResource(R.string.input_title),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        },
        textStyle = TextStyle(
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}

@Composable
private fun ContentText() {
    Text(
        text = stringResource(R.string.content_note),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
    )
}

@Composable
private fun ContentField(
    noteItemUi: NoteItemUi,
    onContentChange: (String) -> Unit
) {
    TextField(
        value = noteItemUi.content,
        onValueChange = onContentChange,
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        placeholder = {
            Text(
                stringResource(R.string.input_content),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        },
        textStyle = TextStyle(
            fontSize = 16.sp,
            lineHeight = 24.sp,
            color = MaterialTheme.colorScheme.onSurface
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}

@Composable
private fun SaveNoteButton(onSaveNoteClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomEnd
    ) {
        FloatingActionButton(
            onClick = { onSaveNoteClick },
            modifier = Modifier.padding(bottom = 10.dp, end = 16.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 6.dp,
                pressedElevation = 12.dp
            )
        ) {
            Row(modifier = Modifier.padding(8.dp)) {
                Text(
                    text = stringResource(R.string.save),
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(end = 8.dp)
                )

                Icon(
                    imageVector = Icons.Default.Done,
                    contentDescription = stringResource(R.string.save),
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}