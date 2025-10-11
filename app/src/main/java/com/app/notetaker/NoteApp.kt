package com.app.notetaker

import android.app.Application
import com.app.notetaker.di.alarmSchedulerModule
import com.app.notetaker.di.databaseModule
import com.app.notetaker.di.noteDetailsModule
import com.app.notetaker.di.noteListModule
import com.app.notetaker.di.noteRepositoryModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class NoteApp : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@NoteApp)

            modules(
                noteListModule,
                noteDetailsModule,
                databaseModule,
                noteRepositoryModule,
                alarmSchedulerModule
            )
        }
    }
}