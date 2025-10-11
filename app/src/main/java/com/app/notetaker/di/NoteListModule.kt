package com.app.notetaker.di

import com.app.notetaker.domain.usecase.CancelNoteReminderUseCase
import com.app.notetaker.domain.usecase.CreateNoteUseCase
import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNotesUseCase
import com.app.notetaker.presentation.viewmodel.notelist.NoteListViewModel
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

    single<CoroutineDispatcher> { Dispatchers.IO }

    viewModelOf(::NoteListViewModel)
}