package com.miltoncode.notepad.ui.screens.home

import com.miltoncode.notepad.domain.entities.Note

sealed interface HomeScreenState {
    object Idle : HomeScreenState
    data class Success(val data: List<Note>) : HomeScreenState
    data class Error(val message: String) : HomeScreenState
}

