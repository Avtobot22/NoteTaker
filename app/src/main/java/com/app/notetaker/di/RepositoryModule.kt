package com.app.notetaker.di

import com.app.notetaker.data.repository.Repository
import com.app.notetaker.data.repository.RepositoryImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::RepositoryImpl) bind Repository::class
}