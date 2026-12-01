package com.miltoncode.notepad.di

import android.app.Application
import androidx.room.Room
import com.miltoncode.notepad.data.local.NoteDatabase
import com.miltoncode.notepad.data.repository.NoteRepositoryImpl
import com.miltoncode.notepad.domain.repository.NoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {

    @Provides
    @Singleton
    fun provideNoteDatabase(app: Application): NoteDatabase {
        return Room.databaseBuilder(
            app,
            NoteDatabase::class.java,
            NoteDatabase.DATABASE_NAME
        ).build()
    }

}
