package com.app.notetaker.di

import com.app.notetaker.domain.repository.NoteRepository
import com.app.notetaker.data.repository.NoteRepositoryImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val noteRepositoryModule = module {
    singleOf(::NoteRepositoryImpl) bind NoteRepository::class
}