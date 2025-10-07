package com.app.notetaker.presentation.ui.screens.noteslist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.app.notetaker.presentation.mappers.dateFormatter
import com.app.notetaker.presentation.models.NoteItemUi
import java.util.Date

@Composable
fun NoteItemCard(noteItemUi: NoteItemUi, onNoteClick: (Long) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onNoteClick(noteItemUi.id) },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            NoteTitle(title = noteItemUi.title)

            Spacer(modifier = Modifier.height(8.dp))

            NotePreviewContent(noteItemUi.content)

            Spacer(modifier = Modifier.height(8.dp))

            NoteDate(date = noteItemUi.createdAt)
        }
    }
}

@Composable
private fun NoteDate(date: Date) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        NoteDataIcon()

        Spacer(modifier = Modifier.width(4.dp))

        NoteDataText(date)
    }
}

@Composable
private fun NoteDataIcon() {
    Icon(
        imageVector = Icons.Default.DateRange,
        contentDescription = null,
        modifier = Modifier.size(16.dp),
        tint = MaterialTheme.colorScheme.onSurfaceVariant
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
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
private fun NotePreviewContent(content: String) {
    Text(
        text = content,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}