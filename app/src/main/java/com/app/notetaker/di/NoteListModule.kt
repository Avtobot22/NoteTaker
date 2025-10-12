package com.app.notetaker.di

import com.app.notetaker.domain.usecase.CancelNoteReminderUseCase
import com.app.notetaker.domain.usecase.CreateNoteUseCase
import com.app.notetaker.domain.usecase.DeleteNotePasswordUseCase
import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNotePasswordUseCase
import com.app.notetaker.domain.usecase.GetNotesUseCase
import com.app.notetaker.domain.usecase.SetNotePasswordUseCase
import com.app.notetaker.presentation.ui.screens.noteslist.viewmodel.NoteListViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val noteListModule = module {

    factoryOf(::GetNotesUseCase)
    factoryOf(::CreateNoteUseCase)
    factoryOf(::DeleteNoteUseCase)
    factoryOf(::CancelNoteReminderUseCase)
    factoryOf(::SetNotePasswordUseCase)
    factoryOf(::GetNotePasswordUseCase)
    factoryOf(::DeleteNotePasswordUseCase)

    single<CoroutineDispatcher> { Dispatchers.IO }

    viewModelOf(::NoteListViewModel)
}