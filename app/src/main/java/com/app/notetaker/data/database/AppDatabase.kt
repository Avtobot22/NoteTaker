package com.app.notetaker.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.app.notetaker.data.database.dao.NoteDao
import com.app.notetaker.data.database.entity.NoteEntity

@Database(entities = [NoteEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}