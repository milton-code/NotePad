package com.miltoncode.notepad.ui.screens.home.utils

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.miltoncode.notepad.domain.entities.Note

@Composable
fun NoteListScreen(
    modifier: Modifier = Modifier,
    notes: List<Note>,
    onNewNoteClick: () -> Unit,
    onNoteClick: (Int) -> Unit
){
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewNoteClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Cree una nueva nota"
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(notes, key = {note -> note.id}) { note ->
                NoteItem(
                    note = note,
                    onClick = { onNoteClick(note.id) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NoteListScreenPreview() {
    NoteListScreen(
        notes = listOf(
            Note(id = 1, title = "Nota 1", content = "Contenido de la nota 1", timestamp = System.currentTimeMillis()),
            Note(id = 2, title = "Nota 2", content = "Contenido de la nota 2", timestamp = System.currentTimeMillis())
        ),
        onNewNoteClick = {},
        onNoteClick = {}
    )
}
