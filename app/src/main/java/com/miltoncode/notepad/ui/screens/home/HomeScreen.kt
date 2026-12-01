package com.miltoncode.notepad.ui.screens.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.miltoncode.notepad.R
import com.miltoncode.notepad.domain.entities.Note
import com.miltoncode.notepad.ui.NotePadTopAppBar
import com.miltoncode.notepad.ui.navigation.NavigationDestination
import com.miltoncode.notepad.ui.screens.home.utils.EmptyListScreen
import com.miltoncode.notepad.ui.screens.home.utils.NoteListScreen

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: HomeViewModel
) {
    val homeScreenState = viewModel.homeScreenState.collectAsStateWithLifecycle()
    Scaffold(topBar = {
        NotePadTopAppBar(
            title = stringResource(id = R.string.app_name),
            canNavigateBack = false
        )
    }) { innerPadding ->
        HomeScreenContent(
            modifier = modifier.padding(innerPadding),
            homeScreenState = homeScreenState.value,
            onNewNoteClick = {
                navController.navigate(NavigationDestination.NewNote.route)
            },
            onNoteClick = { noteId ->
                navController.navigate("${NavigationDestination.Note.route.substringBefore("/")}/${noteId}")
            }
        )
    }
}

@Composable
fun HomeScreenContent(
    modifier: Modifier = Modifier,
    homeScreenState: HomeScreenState,
    onNewNoteClick: () -> Unit,
    onNoteClick: (Int) -> Unit
) {
    when (homeScreenState) {
        is HomeScreenState.Success -> SuccessScreen(
            onNewNoteClick = onNewNoteClick,
            onNoteClick = onNoteClick,
            notes = homeScreenState.data,
            modifier = modifier
        )

        is HomeScreenState.Error -> ErrorScreen(modifier = modifier)
        else -> {}
    }
}

@Composable
fun SuccessScreen(
    modifier: Modifier = Modifier,
    onNewNoteClick: () -> Unit,
    onNoteClick: (Int) -> Unit,
    notes: List<Note> = emptyList()
) {
    if (notes.isEmpty()) {
        EmptyListScreen(
            modifier = modifier,
            onNewNoteClick = onNewNoteClick
        )
    } else {
        NoteListScreen(
            modifier = modifier,
            notes = notes,
            onNewNoteClick = onNewNoteClick,
            onNoteClick = onNoteClick
        )
    }
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = stringResource(id = R.string.load_notes_error))
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorScreenPreview(modifier: Modifier = Modifier) {
    ErrorScreen(modifier = modifier)
}

val notes = listOf(
    Note(
        id = 1,
        title = "Nota 1",
        content = "Contenido de la nota 1",
        timestamp = System.currentTimeMillis()
    ),
    Note(
        id = 2,
        title = "Nota 2",
        content = "Contenido de la nota 2",
        timestamp = System.currentTimeMillis()
    )
)

@Preview(showBackground = true)
@Composable
fun SuccessScreenPreview(modifier: Modifier = Modifier) {
    SuccessScreen(
        modifier = modifier,
        onNewNoteClick = {},
        onNoteClick = {},
        notes = notes
    )
}
