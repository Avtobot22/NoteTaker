package com.app.notetaker.di

import com.app.notetaker.domain.usecase.DeleteNoteUseCase
import com.app.notetaker.domain.usecase.GetNoteByIdUseCase
import com.app.notetaker.domain.usecase.SaveNoteUseCase
import com.app.notetaker.presentation.viewmodel.notedetails.NoteDetailsViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val noteDetailsModule = module {
    factoryOf(::GetNoteByIdUseCase)
    factoryOf(::SaveNoteUseCase)
    factoryOf(::DeleteNoteUseCase)

    viewModelOf(::NoteDetailsViewModel)
}
