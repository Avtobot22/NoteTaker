package com.app.notetaker.presentation.ui.screens.notedetails.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.notetaker.domain.mappers.toUiModel
import com.app.notetaker.domain.models.NoteStatus
import com.app.notetaker.domain.usecase.CancelNoteReminderUseCase
import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNoteByIdUseCase
import com.app.notetaker.domain.usecase.NoteResult
import com.app.notetaker.domain.usecase.SaveNoteUseCase
import com.app.notetaker.domain.usecase.ScheduleNoteReminderUseCase
import com.app.notetaker.presentation.mappers.toDomainModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch
import okhttp3.internal.toImmutableList

class NoteDetailsViewModel(
    private val getNoteByIdUseCase: GetNoteByIdUseCase,
    private val saveNoteUseCase: SaveNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val scheduleNoteReminderUseCase: ScheduleNoteReminderUseCase,
    private val cancelNoteReminderUseCase: CancelNoteReminderUseCase,
) : ViewModel() {
    private val _noteDetailsUiState =
        MutableLiveData<NoteDetailsUiState>(NoteDetailsUiState.Loading)
    val noteDetailsUiState: LiveData<NoteDetailsUiState> = _noteDetailsUiState

    private val _newTag = MutableLiveData("")
    val newTag: LiveData<String> = _newTag

    val handler = CoroutineExceptionHandler { _, exception ->
        Log.e("NoteDetailsViewModel", exception.message.toString())
        _noteDetailsUiState.value =
            NoteDetailsUiState.Error(exception.message ?: "Неизвестная ошибка")
    }

    fun loadNoteById(id: Int) {
        _noteDetailsUiState.value = NoteDetailsUiState.Loading
        viewModelScope.launch(handler) {
            val noteItem = getNoteByIdUseCase(id)

            when (noteItem) {
                is NoteResult.Success -> {
                    _noteDetailsUiState.value =
                        NoteDetailsUiState.Content(noteItem.note.toUiModel())
                }

                is NoteResult.NotFound -> {
                    _noteDetailsUiState.value = NoteDetailsUiState.Error("Заметка не найдена")
                }
            }
        }
    }

    fun retry(noteId: Int) {
        loadNoteById(noteId)
    }

    fun onTitleChange(newTitle: String) {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            val updatedNote = currentState.note.copy(title = newTitle)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
        }
    }

    fun onContentChange(newContent: String) {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            val updatedNote = currentState.note.copy(content = newContent)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
        }
    }

    fun onSaveNote() {
        saveNoteWithStatus(NoteStatus.ACTIVE)
    }

    fun onSaveNoteAsDraft() {
        saveNoteWithStatus(NoteStatus.DRAFT)
    }

    private fun saveNoteWithStatus(noteStatus: NoteStatus) {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            viewModelScope.launch(handler) {
                val isNotEmpty =
                    currentState.note.title.isNotEmpty() || currentState.note.content.isNotEmpty()
                if (isNotEmpty) {
                    val note = currentState.note.copy(noteStatus = noteStatus).toDomainModel()
                    saveNoteUseCase(note)
                    scheduleNoteReminderUseCase(note)
                } else {
                    deleteNoteUseCase(currentState.note.id)
                    cancelNoteReminderUseCase(currentState.note.id)
                }
            }
        }
    }

    fun onNewTagChange(newTag: String) {
        _newTag.value = newTag
    }

    fun onAddTag() {
        val currentTagValue = _newTag.value
        val currentState = _noteDetailsUiState.value

        if (!currentTagValue.isNullOrBlank() && currentState is NoteDetailsUiState.Content) {
            val trimmedTag = currentTagValue.trim()
            val updatedTags = currentState.note.tags.toMutableList().apply {
                if (!contains(trimmedTag)) {
                    add(trimmedTag)
                }
            }.toImmutableList()
            val updatedNote = currentState.note.copy(tags = updatedTags)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
            _newTag.value = ""
        }
    }

    fun onRemoveTag(tag: String) {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            val updatedTags = currentState.note.tags.toMutableList().apply {
                remove(tag)
            }.toImmutableList()
            val updatedNote = currentState.note.copy(tags = updatedTags)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
        }
    }

    fun onAddImage(imageUri: String) {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            val updatedImages = currentState.note.imageUris.toMutableList().apply {
                add(imageUri)
            }.toImmutableList()
            val updatedNote = currentState.note.copy(imageUris = updatedImages)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
        }
    }

    fun onRemoveImage(imageUri: String) {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            val updatedImages = currentState.note.imageUris.toMutableList().apply {
                remove(imageUri)
            }.toImmutableList()
            val updatedNote = currentState.note.copy(imageUris = updatedImages)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
        }
    }

    fun onSetReminder(reminderTime: Long) {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            val updatedNote = currentState.note.copy(reminderTime = reminderTime)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
        }
    }

    fun onClearReminder() {
        val currentState = _noteDetailsUiState.value
        if (currentState is NoteDetailsUiState.Content) {
            val updatedNote = currentState.note.copy(reminderTime = null)
            _noteDetailsUiState.value = NoteDetailsUiState.Content(updatedNote)
        }
    }
}