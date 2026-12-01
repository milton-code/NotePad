package com.miltoncode.notepad.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.miltoncode.notepad.ui.screens.home.HomeScreen
import com.miltoncode.notepad.ui.screens.home.HomeViewModel
import com.miltoncode.notepad.ui.screens.new_note.NewNoteScreen
import com.miltoncode.notepad.ui.screens.new_note.NewNoteViewModel
import com.miltoncode.notepad.ui.screens.note.NoteScreen
import com.miltoncode.notepad.ui.screens.note.NoteViewModel

@Composable
fun NotePadNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = NavigationDestination.Home.route
    ) {
        composable(route = NavigationDestination.Home.route) {
            val viewModel: HomeViewModel = hiltViewModel()
            HomeScreen(
                navController = navController,
                viewModel = viewModel,
                modifier = modifier
            )
        }
        composable(route = NavigationDestination.NewNote.route) {
            val viewModel: NewNoteViewModel = hiltViewModel()
            NewNoteScreen(
                modifier = modifier,
                navController = navController,
                viewModel = viewModel
            )
        }
        composable(
            route = NavigationDestination.Note.route,
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.IntType
                    nullable = false
                }
            )
        ) {
            val viewModel: NoteViewModel = hiltViewModel()
            NoteScreen(
                modifier = modifier,
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}
