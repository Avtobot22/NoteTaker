package com.app.notetaker.presentation.ui.screens.noteslist.components

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.app.notetaker.R

private const val CONTENT_TYPE = "image/*"

@Composable
fun ImageAttachmentSection(
    imageUris: List<String>,
    onAddImage: (String) -> Unit,
    onRemoveImage: (String) -> Unit
) {
    val context = LocalContext.current
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            context.contentResolver.takePersistableUriPermission(
                it,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            onAddImage(it.toString())
        }
    }

    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            stringResource(R.string.images),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(imageUris) { uri ->
                ImageAttachmentItem(uri, onRemoveImage)
            }
            item {
                AddImageButton(imagePickerLauncher)
            }
        }
    }
}

@Composable
private fun ImageAttachmentItem(uri: String, onRemoveImage: (String) -> Unit) {
    Box {
        Image(uri)
        RemoveButton(onRemoveImage, uri)
    }
}

@Composable
private fun BoxScope.RemoveButton(
    onRemoveImage: (String) -> Unit,
    uri: String
) {
    IconButton(
        onClick = { onRemoveImage(uri) },
        modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(4.dp)
            .size(12.dp)
            .background(
                MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
                CircleShape
            )
    ) {
        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = stringResource(R.string.remove_image),
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(12.dp)
        )
    }
}

@Composable
private fun Image(uri: String) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(uri)
            .crossfade(true)
            .build(),
        contentDescription = stringResource(R.string.added_image),
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(80.dp)
            .clip(RoundedCornerShape(8.dp))
    )
}

@Composable
private fun AddImageButton(imagePickerLauncher: ManagedActivityResultLauncher<Array<String>, Uri?>) {
    Box(
        modifier = Modifier
            .size(80.dp)
            .clip(RoundedCornerShape(8.dp))
            .border(
                1.dp,
                MaterialTheme.colorScheme.primaryContainer,
                RoundedCornerShape(8.dp)
            )
            .clickable { imagePickerLauncher.launch(arrayOf(CONTENT_TYPE)) },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = stringResource(R.string.add_image),
            tint = MaterialTheme.colorScheme.primaryContainer
        )
    }
}
