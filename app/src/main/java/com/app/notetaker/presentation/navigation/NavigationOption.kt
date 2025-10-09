package com.app.notetaker.presentation.navigation

import com.app.notetaker.presentation.ui.screens.notedetails.DetailsRoute
import com.app.notetaker.presentation.ui.screens.noteslist.ListRoute
import kotlin.reflect.KClass

enum class NavigationOption(val route: KClass<*>) {
    NOTES(ListRoute::class),
    NOTE_DETAILS(DetailsRoute::class);
}