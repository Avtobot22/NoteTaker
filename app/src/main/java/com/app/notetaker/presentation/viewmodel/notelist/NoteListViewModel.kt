package com.app.notetaker.presentation.viewmodel.notelist

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.notetaker.domain.usecase.CreateNoteUseCase
import com.app.notetaker.domain.usecase.GetNotesUseCase
import com.app.notetaker.domain.usecase.NoteResult
import com.app.notetaker.presentation.mappers.toUiModel
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch

class NoteListViewModel(
    private val getNotesUseCase: GetNotesUseCase,
    private val createNoteUseCase: CreateNoteUseCase
) : ViewModel() {
    private val _noteListUiState = MutableLiveData<NoteListUiState>(NoteListUiState.Loading)
    val noteListUiState: LiveData<NoteListUiState> = _noteListUiState

    private val _navigationEvent = MutableLiveData<NoteListNavigationEvent?>()
    val navigationEvent: LiveData<NoteListNavigationEvent?> = _navigationEvent

    val handler = CoroutineExceptionHandler { _, exception ->
        Log.e("NoteListViewModel", exception.message.toString())
        _noteListUiState.value = NoteListUiState.Error(exception.message ?: "Неизвестная ошибка")
    }

    fun getNotes() {
        _noteListUiState.value = NoteListUiState.Loading
        viewModelScope.launch(handler) {
            val notes = getNotesUseCase()
            val notesUi = notes.map { it.toUiModel() }
            _noteListUiState.value = NoteListUiState.Content(notesUi)
        }
    }

    fun retry() {
        getNotes()
    }

    fun onCreateNoteClick() {
        viewModelScope.launch(handler) {
            when (val result = createNoteUseCase()) {
                is NoteResult.Success -> {
                    _navigationEvent.value =
                        NoteListNavigationEvent.NavigateToNoteDetails(result.note.id)
                }

                is NoteResult.NotFound -> {
                    _noteListUiState.value = NoteListUiState.Error("Не удалось создать заметку")
                }
            }
        }
    }

    fun onNavigationHandled() {
        _navigationEvent.value = null
    }
}