package com.app.notetaker.presentation.viewmodel.notedetails

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.notetaker.domain.usecase.GetNoteByIdUseCase
import com.app.notetaker.domain.usecase.NoteByIdResult
import com.app.notetaker.domain.usecase.SaveNoteUseCase
import com.app.notetaker.presentation.mappers.toUiModel
import com.app.notetaker.presentation.viewmodel.notelist.NoteListUiState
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

    fun loadNoteById(id: Long?) {
        _noteDetailsUiState.value = NoteDetailsUiState.Loading
        viewModelScope.launch(handler) {
            if (id == null) {
//                val note = createNoteUseCase()
                _noteDetailsUiState.value = NoteDetailsUiState.Content()
            }
            val noteItem = getNoteByIdUseCase(id)

            when (noteItem) {
                is NoteByIdResult.Success -> {
                    _noteDetailsUiState.value =
                        NoteDetailsUiState.Content(noteItem.note.toUiModel())
                }

                is NoteByIdResult.NotFound -> {
                    _noteDetailsUiState.value = NoteDetailsUiState.Error("Заметка не найдена")
                }
            }
        }

    }

}