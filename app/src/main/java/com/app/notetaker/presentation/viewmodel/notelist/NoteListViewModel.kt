package com.app.notetaker.presentation.viewmodel.notelist

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.notetaker.domain.usecase.CreateNoteUseCase
import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNotesUseCase
import com.app.notetaker.domain.usecase.NoteResult
import com.app.notetaker.presentation.mappers.toUiModel
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.launch

class NoteListViewModel(
    private val getNotesUseCase: GetNotesUseCase,
    private val createNoteUseCase: CreateNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase
) : ViewModel() {
    private val _noteListUiState = MutableLiveData<NoteListUiState>(NoteListUiState.Loading)
    val noteListUiState: LiveData<NoteListUiState> = _noteListUiState

    private val _navigationEvent = MutableLiveData<NoteListNavigationEvent?>()
    val navigationEvent: LiveData<NoteListNavigationEvent?> = _navigationEvent

    private val _searchQuery = MutableLiveData("")
    val searchQuery: LiveData<String> = _searchQuery

    private var allNotes: List<NoteItemUi> = emptyList()

    val handler = CoroutineExceptionHandler { _, exception ->
        Log.e("NoteListViewModel", exception.message.toString())
        _noteListUiState.value = NoteListUiState.Error(exception.message ?: "Неизвестная ошибка")
    }

    fun getNotes() {
        _noteListUiState.value = NoteListUiState.Loading
        viewModelScope.launch(handler) {
            val notes = getNotesUseCase()
            _noteListUiState.value = if (notes.isEmpty()) {
                NoteListUiState.Empty
            } else {
                val notesUi = notes.map { it.toUiModel() }
                allNotes = notesUi
                NoteListUiState.Content(notesUi)
            }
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

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        filterNotes(query)
    }

    private fun filterNotes(query: String) {
        val currentState = _noteListUiState.value
        if (currentState is NoteListUiState.Content) {
            val filteredNotes = if (query.isEmpty()) {
                allNotes
            } else {
                allNotes.filter { note ->
                    note.title.contains(query, ignoreCase = true)
                }
            }
            _noteListUiState.value = NoteListUiState.Content(filteredNotes)
        }
    }

    fun deleteNote(noteId: Int) {
        viewModelScope.launch(handler) {
            deleteNoteUseCase(noteId)
            getNotes()
        }
    }
}