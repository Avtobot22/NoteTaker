package com.app.notetaker.presentation.viewmodel.notelist

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.notetaker.domain.mappers.toUiModel
import com.app.notetaker.domain.usecase.CreateNoteUseCase
import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNotesUseCase
import com.app.notetaker.domain.usecase.NoteResult
import com.app.notetaker.presentation.models.NoteItemUi
import com.app.notetaker.presentation.navigation.NoteListNavigationEvent
import com.app.notetaker.presentation.ui.screens.noteslist.components.SortCriteria
import kotlinx.coroutines.*

class NoteListViewModel(
    private val dispatcher: CoroutineDispatcher,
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

    private val _selectedTags = MutableLiveData<Set<String>>(emptySet())
    val selectedTags: LiveData<Set<String>> = _selectedTags

    private val _sortCriteria = MutableLiveData<SortCriteria>(SortCriteria.DateDesc)
    val sortCriteria: LiveData<SortCriteria> = _sortCriteria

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
            when (val result = withContext(dispatcher) { createNoteUseCase() }) {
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
