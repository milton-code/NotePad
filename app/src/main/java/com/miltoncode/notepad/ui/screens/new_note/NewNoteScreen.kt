package com.miltoncode.notepad.ui.screens.new_note

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.miltoncode.notepad.ui.NotePadTopAppBar
import kotlinx.coroutines.flow.collectLatest

@Composable
fun NewNoteScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: NewNoteViewModel
) {
    val noteState = viewModel.noteState.collectAsStateWithLifecycle()
    val displayTitle = noteState.value.title

    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    LaunchedEffect(key1 = true) {
        viewModel.eventFlow.collectLatest { event ->
            when (event) {
                is NewNoteViewModel.UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = context.resources.getString(event.messageResId)
                    )
                }
                is NewNoteViewModel.UiEvent.SaveNoteSuccess -> {
                    navController.navigateUp()
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            NotePadTopAppBar(
                title = displayTitle,
                canNavigateBack = true,
                navigateUp = { navController.navigateUp() },
                canSave = true,
                saveNote = {
                    viewModel.saveNote(noteState.value)
                },
                onBarClickEnabled = true,
                onTitleChanged = { newTitle ->
                    viewModel.setTitle(newTitle)
                }
            )
        }
    ) { innerPadding ->
        var isFocused by remember { mutableStateOf(false) }

        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(
                    top = innerPadding.calculateTopPadding(),
                    bottom = if (isFocused) 0.dp else innerPadding.calculateBottomPadding()
                )
        ) {
            NewNoteScreenContent(
                content = noteState.value.content,
                onContentChange = { newContent ->
                    viewModel.setContent(newContent)
                },
                onFocusChanged = { focused ->
                    isFocused = focused
                }
            )
        }
    }
}

@Composable
fun NewNoteScreenContent(
    content: String,
    onContentChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    onFocusChanged: (Boolean) -> Unit = {}
) {
    TextField(
        value = content,
        onValueChange = onContentChange,
        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
        placeholder = {
            Text(
                text = "Escribe tus apuntes aquí...",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray
            )
        },
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .onFocusChanged { focusState ->
                onFocusChanged(focusState.isFocused)
            },
        textStyle = MaterialTheme.typography.bodyLarge,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Preview(showBackground = true)
@Composable
fun NewNoteScreenContentPreview() {
    NewNoteScreenContent(
        content = "Ejemplo de nota...",
        onContentChange = {}
    )
}
