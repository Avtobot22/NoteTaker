package com.app.notetaker.presentation.ui.screens.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.app.notetaker.presentation.navigation.AppNavigation

@Composable
fun MyApp() {
    val navigationController = rememberNavController()

    Scaffold { paddingValues ->
        AppNavigation(
            modifier = Modifier.padding(paddingValues),
            navController = navigationController
        )
    }
}

