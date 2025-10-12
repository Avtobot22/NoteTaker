package com.app.notetaker.di

import com.app.notetaker.domain.scheduler.AlarmScheduler
import com.app.notetaker.data.scheduler.AlarmSchedulerImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val alarmSchedulerModule = module {
    singleOf(::AlarmSchedulerImpl) bind AlarmScheduler::class
}