package com.app.notetaker.presentation.ui.screens.noteslist.components

sealed interface SortCriteria {
    data object DateDesc : SortCriteria
    data object DateAsc : SortCriteria
    data object TitleAsc : SortCriteria
    data object TitleDesc : SortCriteria
}