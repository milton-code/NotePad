package com.miltoncode.notepad.ui.screens.note

import com.miltoncode.notepad.domain.entities.Note

interface NoteScreenState {
    object Idle : NoteScreenState
    data class NoteLoaded(val note: Note) : NoteScreenState
    data class NoteLoadingError(val message: String) : NoteScreenState
}