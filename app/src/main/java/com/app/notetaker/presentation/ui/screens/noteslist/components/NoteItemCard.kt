package com.app.notetaker.presentation.ui.screens.noteslist.components

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.app.notetaker.domain.models.NoteStatus
import com.app.notetaker.presentation.mappers.dateFormatter
import com.app.notetaker.presentation.mappers.noteStatusFormatter
import com.app.notetaker.presentation.models.NoteItemUi
import java.util.Date

@Composable
fun NoteItemCard(
    noteItemUi: NoteItemUi,
    onNoteClick: (Int) -> Unit,
    onNoteLongPress: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .pointerInput(noteItemUi.id) {
                detectTapGestures(
                    onTap = { onNoteClick(noteItemUi.id) },
                    onLongPress = { onNoteLongPress(noteItemUi.id) }
                )
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            NoteTitle(title = noteItemUi.title)

            NoteTags(tags = noteItemUi.tags)

            NoteContent(noteItemUi)

            NoteDate(noteItemUi = noteItemUi)
        }
    }
}

@Composable
private fun NoteContent(noteItemUi: NoteItemUi) {
    when {
        noteItemUi.hasPassword -> HiddenNoteContent()
        noteItemUi.content.isNotBlank() -> NotePreviewContent(noteItemUi.content)
    }
}

@Composable
private fun NoteDate(noteItemUi: NoteItemUi) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        NoteDataIcon()

        NoteDataText(noteItemUi.createdAt)

        NoteStatus(noteItemUi.noteStatus)
    }
}

@Composable
private fun NoteDataIcon() {
    Icon(
        imageVector = Icons.Default.DateRange,
        contentDescription = null,
        modifier = Modifier
            .size(16.dp)
            .width(4.dp),
        tint = MaterialTheme.colorScheme.onSurfaceVariant,

        )
}

@Composable
private fun NoteDataText(date: Date) {
    Text(
        text = dateFormatter(date),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
private fun NoteTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontWeight = FontWeight.Bold,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun NotePreviewContent(content: String) {
    Text(
        text = content,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun HiddenNoteContent() {
    Text(
        text = "######################",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(bottom = 8.dp),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

@Composable
private fun NoteStatus(noteStatus: NoteStatus) {
    Text(
        text = noteStatusFormatter(noteStatus),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .padding(start = 8.dp)
    )
}

@Composable
private fun NoteTags(tags: List<String>) {
    Row(
        modifier = Modifier
            .horizontalScroll(rememberScrollState())
    ) {
        for (tag in tags) {
            NoteTag(tag)
        }
    }
}

@Composable
private fun NoteTag(tag: String) {
    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = Modifier
            .padding(bottom = 8.dp)
    ) {
        Text(
            text = tag,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}