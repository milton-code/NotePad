package com.miltoncode.notepad.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.miltoncode.notepad.ui.navigation.NotePadNavHost

@Composable
fun NotePadApp(
    navController: NavHostController = rememberNavController()
) {
    NotePadNavHost(
        navController = navController,
        modifier = Modifier
    )
}