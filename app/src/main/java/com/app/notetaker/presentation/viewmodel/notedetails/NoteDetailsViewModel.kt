package com.app.notetaker.presentation.viewmodel.notedetails

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.notetaker.domain.usecase.GetNoteByIdUseCase
import com.app.notetaker.domain.usecase.NoteResult
import com.app.notetaker.domain.usecase.SaveNoteUseCase
import com.app.notetaker.presentation.mappers.toUiModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch

class NoteDetailsViewModel(
    private val getNoteByIdUseCase: GetNoteByIdUseCase,
    private val saveNoteUseCase: SaveNoteUseCase,
) : ViewModel() {
    private val _noteDetailsUiState =
        MutableLiveData<NoteDetailsUiState>(NoteDetailsUiState.Loading)
    val noteDetailsUiState: LiveData<NoteDetailsUiState> = _noteDetailsUiState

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
}