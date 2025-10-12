package com.app.notetaker.presentation.navigation

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.app.notetaker.presentation.ui.screens.main.ENTER_TRANSITION
import com.app.notetaker.presentation.ui.screens.main.EXIT_TRANSITION
import com.app.notetaker.presentation.ui.screens.main.POP_ENTER_TRANSITION
import com.app.notetaker.presentation.ui.screens.main.POP_EXIT_TRANSITION
import com.app.notetaker.presentation.ui.screens.notedetails.DetailsRoute
import com.app.notetaker.presentation.ui.screens.notedetails.NoteDetailsScreen
import com.app.notetaker.presentation.ui.screens.noteslist.ListRoute
import com.app.notetaker.presentation.ui.screens.noteslist.NoteListScreen
import com.app.notetaker.presentation.ui.screens.notedetails.viewmodel.NoteDetailsViewModel
import com.app.notetaker.presentation.ui.screens.noteslist.viewmodel.NoteListViewModel
import org.koin.androidx.compose.koinViewModel


@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    setOnNavigationUpAction: (() -> Unit) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = ListRoute,
        modifier = modifier
    ) {
        animatedComposable<ListRoute> {
            val noteListViewModel: NoteListViewModel = koinViewModel()
            NoteListScreen(
                noteListViewModel = noteListViewModel,
                onNoteClick = { noteId ->
                    navController.navigate(DetailsRoute(noteId))
                }
            )
        }

        animatedComposable<DetailsRoute> {
            val destination = it.toRoute<DetailsRoute>()
            val detailsViewModel: NoteDetailsViewModel = koinViewModel()
            NoteDetailsScreen(
                noteDetailsViewModel = detailsViewModel,
                noteId = destination.noteId,
                onNavigateBack = { navController.navigateUp() },
                setOnNavigationUpAction = setOnNavigationUpAction
            )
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
