package com.miltoncode.notepad.data.repository

import com.miltoncode.notepad.data.local.NoteDatabase
import com.miltoncode.notepad.data.local.mapper.toDomain
import com.miltoncode.notepad.data.local.mapper.toEntity
import com.miltoncode.notepad.domain.entities.Note
import com.miltoncode.notepad.domain.repository.NoteRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteRepositoryImpl @Inject constructor(
    noteDatabase: NoteDatabase
) : NoteRepository {
    private val dao = noteDatabase.noteDao

    override fun getNotes(): Flow<List<Note>> {
        return dao.getNotes().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getNoteById(id: Int): Flow<Note?> {
        return dao.getNoteById(id).map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun insertNote(note: Note) {
        dao.insertNote(note.toEntity())
    }

    override suspend fun deleteNote(note: Note) {
        dao.deleteNote(note.toEntity())
    }
}
