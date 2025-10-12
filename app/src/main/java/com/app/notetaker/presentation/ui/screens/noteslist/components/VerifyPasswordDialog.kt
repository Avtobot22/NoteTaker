package com.app.notetaker.presentation.ui.screens.noteslist.components

import androidx.compose.runtime.Composable
import com.app.notetaker.presentation.ui.components.PasswordDialog

@Composable
fun VerifyPasswordDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
    isError: Boolean
) {
    PasswordDialog(
        title = "Введите пароль, чтобы получить доступ к заметке",
        dialogTitle = "Требуется пароль",
        onDismiss = onDismiss,
        onConfirm = onConfirm,
        isError = isError
    )
}