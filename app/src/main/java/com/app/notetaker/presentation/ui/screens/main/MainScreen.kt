package com.app.notetaker.presentation.ui.screens.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.app.notetaker.data.mocks.mockNotes
import com.app.notetaker.presentation.ui.screens.noteslist.ListRoute
import com.app.notetaker.presentation.ui.screens.noteslist.NoteListScreen
import com.app.notetaker.presentation.viewmodel.notelist.NoteListViewModel
import org.koin.androidx.compose.koinViewModel
import androidx.compose.animation.AnimatedContentScope
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.app.notetaker.presentation.ui.screens.notedetails.DetailsRoute
import com.app.notetaker.presentation.viewmodel.notedetails.NoteDetailsViewModel

@Composable
fun MyApp(
    modifier: Modifier = Modifier,
    noteListViewModel: NoteListViewModel = koinViewModel()
) {
    val navigationController = rememberNavController()

    LaunchedEffect(key1 = Unit) {
        noteListViewModel.getNotes()
    }

    Scaffold(modifier = modifier) { paddingValues ->
        NavHost(
            navController = navigationController,
            startDestination = ListRoute,
            modifier = Modifier.padding(paddingValues)
        ) {
            animatedComposable<ListRoute> {
                NoteListScreen(
                    noteListViewModel = noteListViewModel,
                    onNoteClick = { noteId ->
                        navigationController.navigate(DetailsRoute(noteId))
                    },
                    onCreateNoteClick = {
                        navigationController.navigate(DetailsRoute(null))
                    }
                )
            }
            animatedComposable<DetailsRoute> {
                val destination = it.toRoute<DetailsRoute>()
                val detailsViewModel = koinViewModel<NoteDetailsViewModel>()
                LaunchedEffect(key1 = Unit) {
                    detailsViewModel.loadNoteById(destination.noteId)
                }
            }
        }
    }
}

inline fun <reified T : Any> NavGraphBuilder.animatedComposable(noinline block: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit) {
    composable<T>(
        enterTransition = ENTER_TRANSITION,
        exitTransition = EXIT_TRANSITION,
        popEnterTransition = POP_ENTER_TRANSITION,
        popExitTransition = POP_EXIT_TRANSITION,
        content = block
    )
}