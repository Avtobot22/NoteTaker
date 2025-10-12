package com.app.notetaker.di

import com.app.notetaker.domain.usecase.CancelNoteReminderUseCase
import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNoteByIdUseCase
import com.app.notetaker.domain.usecase.SaveNoteUseCase
import com.app.notetaker.domain.usecase.ScheduleNoteReminderUseCase
import com.app.notetaker.presentation.ui.screens.notedetails.viewmodel.NoteDetailsViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val noteDetailsModule = module {

    factoryOf(::GetNoteByIdUseCase)
    factoryOf(::SaveNoteUseCase)
    factoryOf(::DeleteNoteUseCase)
    factoryOf(::CancelNoteReminderUseCase)
    factoryOf(::ScheduleNoteReminderUseCase)

    single<CoroutineDispatcher> { Dispatchers.IO }

    viewModelOf(::NoteDetailsViewModel)
}
