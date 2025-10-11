package com.app.notetaker.presentation.ui.screens.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.rememberNavController
import com.app.notetaker.R
import com.app.notetaker.presentation.navigation.AppNavigation
import com.app.notetaker.presentation.navigation.NavigationOption
import com.app.notetaker.presentation.ui.components.Title

@Composable
fun MyApp() {
    val navController = rememberNavController()
    var selectedTab by rememberSaveable { mutableStateOf(NavigationOption.NOTES) }
    var onNavigationUpAction by remember { mutableStateOf<() -> Unit>({ navController.navigateUp() }) }


    navController.addOnDestinationChangedListener { _, destination, _ ->
        val openedOption = NavigationOption.entries.firstOrNull { destination.hasRoute(it.route) }
        if (openedOption != null) {
            selectedTab = openedOption
        }
        if (openedOption != NavigationOption.NOTE_DETAILS) {
            onNavigationUpAction = { navController.navigateUp() }
        }
    }

    Scaffold(topBar = {
        AppTopBar(
            selectedTab = selectedTab,
            onNavigationUpAction = onNavigationUpAction
        )
    }) { paddingValues ->
        AppNavigation(
            modifier = Modifier.padding(paddingValues),
            navController = navController,
            setOnNavigationUpAction = { action -> onNavigationUpAction = action }
        )
    }
}

@Composable
private fun AppTopBar(
    selectedTab: NavigationOption,
    onNavigationUpAction: () -> Unit
) {
    when (selectedTab) {
        NavigationOption.NOTES ->
            Title(text = stringResource(id = R.string.notes_title))

        NavigationOption.NOTE_DETAILS -> Title(
            text = stringResource(id = R.string.note_title),
            onClick = onNavigationUpAction,
            isShowCancelButton = true
        )
    }
}
