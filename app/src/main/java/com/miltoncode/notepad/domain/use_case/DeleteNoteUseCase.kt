package com.miltoncode.notepad.domain.use_case

import com.miltoncode.notepad.domain.entities.Note
import com.miltoncode.notepad.domain.repository.NoteRepository
import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        repository.deleteNote(note)
    }
}
