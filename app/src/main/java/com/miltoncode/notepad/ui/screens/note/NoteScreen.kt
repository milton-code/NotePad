package com.miltoncode.notepad.ui.screens.note

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.miltoncode.notepad.ui.screens.note.utils.NoteLoadedScreen
import com.miltoncode.notepad.ui.screens.note.utils.NoteLoadingErrorScreen
import kotlinx.coroutines.flow.collectLatest

@Composable
fun NoteScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: NoteViewModel
) {
    val noteState = viewModel.noteState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.eventFlow.collectLatest { event ->
            when (event) {
                is NoteViewModel.UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = context.resources.getString(event.messageResId)
                    )
                }
                is NoteViewModel.UiEvent.SaveNoteSuccess,
                is NoteViewModel.UiEvent.DeleteNoteSuccess -> {
                    navController.navigateUp()
                }
            }
        }
    }

    when (val state = noteState.value) {
        is NoteScreenState.NoteLoaded -> {
            NoteLoadedScreen(
                note = state.note,
                navController = navController,
                snackbarHostState = snackbarHostState,
                onSaveNote = { noteToSave ->
                    viewModel.saveNote(noteToSave)
                },
                onDeleteNote = { noteToDelete ->
                    viewModel.deleteNote(noteToDelete)
                },
                modifier = modifier
            )
        }
        is NoteScreenState.NoteLoadingError -> {
            NoteLoadingErrorScreen(
                modifier = Modifier.fillMaxSize(),
                message = state.message
            )
        }
        else -> { }
    }
}
