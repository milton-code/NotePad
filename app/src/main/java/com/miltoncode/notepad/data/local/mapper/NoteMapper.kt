package com.miltoncode.notepad.data.local.mapper

import com.miltoncode.notepad.data.local.entity.NoteEntity
import com.miltoncode.notepad.domain.entities.Note

fun NoteEntity.toDomain(): Note {
    return Note(
        id =  id,
        title = title,
        content = content,
        timestamp = timestamp
    )
}

fun Note.toEntity(): NoteEntity {
    return NoteEntity(
        id = id,
        title = title,
        content = content,
        timestamp = timestamp
    )
}
