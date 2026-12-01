package com.miltoncode.notepad.ui.screens.note.utils

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.miltoncode.notepad.domain.entities.Note
import com.miltoncode.notepad.ui.NotePadTopAppBar

@Composable
fun NoteLoadedScreen(
    note: Note,
    navController: NavController,
    snackbarHostState: SnackbarHostState,
    onSaveNote: (Note) -> Unit,
    onDeleteNote: (Note) -> Unit,
    modifier: Modifier = Modifier
) {
    var editedTitle by remember(note) { mutableStateOf(note.title) }
    var editedContent by remember(note) { mutableStateOf(note.content) }
    var canSaveState by remember { mutableStateOf(false) }
    var canDeleteState by remember { mutableStateOf(true) }

    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(canSaveState) {
        if (canSaveState) {
            focusRequester.requestFocus()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            NotePadTopAppBar(
                title = editedTitle,
                canNavigateBack = true,
                navigateUp = { navController.navigateUp() },
                canSave = canSaveState,
                canDelete = canDeleteState,
                saveNote = {
                    onSaveNote(
                        note.copy(
                            title = editedTitle,
                            content = editedContent
                        )
                    )
                    canSaveState = false
                },
                deleteNote = { onDeleteNote(note) },
                onBarClickEnabled = canSaveState,
                onTitleChanged = { newTitle ->
                    editedTitle = newTitle
                }
            )
        },
        floatingActionButton = {
            if (!canSaveState) {
                FloatingActionButton(
                    onClick = {
                        canSaveState = true
                        canDeleteState = false
                    },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edite la nota actual"
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(
                    top = innerPadding.calculateTopPadding(),
                    bottom = if (canSaveState) 0.dp else innerPadding.calculateBottomPadding()
                )
        ) {
            if (canSaveState) {
                TextField(
                    value = editedContent,
                    onValueChange = { editedContent = it },
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier
                        .fillMaxSize()
                        .focusRequester(focusRequester)
                        .verticalScroll(rememberScrollState())
                        .imePadding(),
                    textStyle = MaterialTheme.typography.bodyLarge,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            } else {
                Text(
                    text = editedContent,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                )
            }
        }
    }
}
