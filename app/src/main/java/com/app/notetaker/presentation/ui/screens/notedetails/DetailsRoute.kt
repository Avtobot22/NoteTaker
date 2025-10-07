package com.app.notetaker.presentation.ui.screens.notedetails

import kotlinx.serialization.Serializable


@Serializable
data class DetailsRoute(
    val noteId: Long?
)