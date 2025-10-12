package com.app.notetaker.presentation.ui.screens.noteslist.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.notetaker.domain.mappers.toUiModel
import com.app.notetaker.domain.usecase.CreateNoteUseCase
import com.app.notetaker.domain.usecase.DeleteNotePasswordUseCase
import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNotePasswordUseCase
import com.app.notetaker.domain.usecase.GetNotesUseCase
import com.app.notetaker.domain.usecase.SetNotePasswordUseCase
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import com.app.notetaker.presentation.ui.screens.noteslist.components.SortCriteria
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NoteListViewModel(
    private val dispatcher: CoroutineDispatcher,
    private val getNotesUseCase: GetNotesUseCase,
    private val createNoteUseCase: CreateNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val setNotePasswordUseCase: SetNotePasswordUseCase,
    private val deleteNotePasswordUseCase: DeleteNotePasswordUseCase,
    private val getNotePasswordUseCase: GetNotePasswordUseCase
) : ViewModel() {
    private val _noteListUiState = MutableLiveData<NoteListUiState>(NoteListUiState.Loading)
    val noteListUiState: LiveData<NoteListUiState> = _noteListUiState

    private val _navigationEvent = MutableLiveData<NoteListNavigationEvent?>()
    val navigationEvent: LiveData<NoteListNavigationEvent?> = _navigationEvent

    private val _searchQuery = MutableLiveData("")
    val searchQuery: LiveData<String> = _searchQuery

    private val _selectedTags = MutableLiveData<Set<String>>(emptySet())
    val selectedTags: LiveData<Set<String>> = _selectedTags

    private val _sortCriteria = MutableLiveData<SortCriteria>(SortCriteria.DateDesc)
    val sortCriteria: LiveData<SortCriteria> = _sortCriteria

    private val _noteDialogState = MutableLiveData<NoteDialogState>(NoteDialogState.Hidden)
    val noteDialogState: LiveData<NoteDialogState> = _noteDialogState

    private var allNotes: List<NoteItemUi> = emptyList()

    private var searchJob: Job? = null

    val handler = CoroutineExceptionHandler { _, exception ->
        Log.e("NoteListViewModel", exception.message.toString())
        _noteListUiState.value = NoteListUiState.Error(exception.message ?: "Неизвестная ошибка")
    }

    fun getNotes() {
        _noteListUiState.value = NoteListUiState.Loading
        viewModelScope.launch(handler) {
            val notes = withContext(dispatcher) {
                getNotesUseCase()
            }
            allNotes = notes.map { it.toUiModel() }
            applyFiltersAndSort()
        }
    }

    fun onNoteClicked(noteId: Int) {
        viewModelScope.launch(handler) {
            val note = allNotes.find { it.id == noteId }
            if (note?.hasPassword == true) {
                _noteDialogState.value = NoteDialogState.VerifyPasswordToOpen(noteId)
            } else {
                _navigationEvent.value = NoteListNavigationEvent.NavigateToNoteDetails(noteId)
            }
        }
    }

    fun verifyPasswordAndOpen(password: String) {
        val currentState = _noteDialogState.value
        if (currentState is NoteDialogState.VerifyPasswordToOpen) {
            viewModelScope.launch(handler) {
                val noteId = currentState.noteId
                val storedPassword = withContext(dispatcher) { getNotePasswordUseCase(noteId) }
                if (password == storedPassword) {
                    _navigationEvent.value = NoteListNavigationEvent.NavigateToNoteDetails(noteId)
                    onDismissNoteDialog()
                } else {
                    _noteDialogState.value =
                        NoteDialogState.VerifyPasswordToOpen(noteId, isError = true)
                }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)
            applyFiltersAndSort()
        }
    }

    fun onTagSelected(tag: String) {
        val currentTags = _selectedTags.value.orEmpty().toMutableSet()
        if (currentTags.contains(tag)) {
            currentTags.remove(tag)
        } else {
            currentTags.add(tag)
        }
        _selectedTags.value = currentTags
        applyFiltersAndSort()
    }

    fun onSortChanged(criteria: SortCriteria) {
        _sortCriteria.value = criteria
        applyFiltersAndSort()
    }

    fun clearFilters() {
        _searchQuery.value = ""
        _selectedTags.value = emptySet()
        _sortCriteria.value = SortCriteria.DateDesc
        applyFiltersAndSort()
    }

    fun deleteNote(noteId: Int) {
        viewModelScope.launch(handler + dispatcher) {
            deleteNoteUseCase(noteId)
            allNotes = allNotes.filterNot { it.id == noteId }
            applyFiltersAndSort()
        }
    }

    fun retry() {
        getNotes()
    }

    fun onCreateNoteClick() {
        viewModelScope.launch(handler) {
            val result = withContext(dispatcher) { createNoteUseCase() }
            _navigationEvent.value =
                NoteListNavigationEvent.NavigateToNoteDetails(result.id)
        }
    }

    fun onNavigationHandled() {
        _navigationEvent.value = null
    }

    private fun applyFiltersAndSort() {
        val query = _searchQuery.value.orEmpty()
        val tags = _selectedTags.value.orEmpty()
        val criteria = _sortCriteria.value ?: SortCriteria.DateDesc

        viewModelScope.launch(dispatcher) {
            if (allNotes.isEmpty()) {
                _noteListUiState.postValue(NoteListUiState.Empty)
                return@launch
            }

            val filteredNotes = allNotes
                .filter { matchesQuery(it, query) }
                .filter { matchesTags(it, tags) }

            val sortedNotes = sortNotes(filteredNotes, criteria)
            val allAvailableTags = allNotes.flatMap { it.tags }.distinct()

            _noteListUiState.postValue(
                NoteListUiState.Content(sortedNotes, allAvailableTags)
            )
        }
    }

    fun onNoteLongPress(noteId: Int) {
        viewModelScope.launch(handler) {
            val note = allNotes.find { it.id == noteId }
            note?.let {
                if (note.hasPassword) {
                    _noteDialogState.value = NoteDialogState.VerifyAndRemovePassword(noteId)
                } else {
                    _noteDialogState.value = NoteDialogState.SetPassword(noteId)
                }
            }
        }
    }

    fun onDismissNoteDialog() {
        _noteDialogState.value = NoteDialogState.Hidden
    }

    fun setNotePassword(password: String) {
        val currentState = _noteDialogState.value
        if (currentState is NoteDialogState.SetPassword) {
            viewModelScope.launch(handler) {
                val noteId = currentState.noteId
                withContext(dispatcher) {
                    setNotePasswordUseCase(noteId, password)
                }
                allNotes = allNotes.map {
                    if (it.id == noteId) it.copy(hasPassword = true) else it
                }
                applyFiltersAndSort()
            }
        }
        onDismissNoteDialog()
    }

    fun verifyAndRemovePassword(inputPassword: String) {
        val currentState = _noteDialogState.value
        if (currentState is NoteDialogState.VerifyAndRemovePassword) {
            viewModelScope.launch(handler) {
                val noteId = currentState.noteId
                val storedPassword = withContext(dispatcher) { getNotePasswordUseCase(noteId) }
                if (inputPassword == storedPassword) {
                    withContext(dispatcher) {
                        deleteNotePasswordUseCase(noteId)
                    }
                    allNotes = allNotes.map {
                        if (it.id == noteId) it.copy(hasPassword = false) else it
                    }
                    applyFiltersAndSort()
                    onDismissNoteDialog()
                } else {
                    _noteDialogState.value =
                        NoteDialogState.VerifyAndRemovePassword(noteId, isError = true)
                }
            }
        }
    }

    private fun matchesQuery(note: NoteItemUi, query: String): Boolean {
        if (query.isBlank()) return true
        return note.title.contains(query, ignoreCase = true) ||
                note.content.contains(query, ignoreCase = true)
    }

    private fun matchesTags(note: NoteItemUi, tags: Set<String>): Boolean {
        if (tags.isEmpty()) return true
        return note.tags.any { it in tags }
    }

    private fun sortNotes(notes: List<NoteItemUi>, criteria: SortCriteria): List<NoteItemUi> {
        return when (criteria) {
            is SortCriteria.DateDesc -> notes.sortedByDescending { it.createdAt }
            is SortCriteria.DateAsc -> notes.sortedBy { it.createdAt }
            is SortCriteria.TitleAsc -> notes.sortedBy { it.title }
            is SortCriteria.TitleDesc -> notes.sortedByDescending { it.title }
        }
    }
}
