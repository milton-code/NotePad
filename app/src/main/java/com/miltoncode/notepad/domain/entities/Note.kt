package com.miltoncode.notepad.domain.entities

data class Note(
    val id: Int = 0,
    val title: String = "Nueva nota",
    val content: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
