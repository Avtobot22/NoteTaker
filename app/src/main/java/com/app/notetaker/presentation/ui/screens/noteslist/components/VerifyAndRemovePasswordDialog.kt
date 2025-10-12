package com.app.notetaker.presentation.ui.screens.noteslist.components

import androidx.compose.runtime.Composable
import com.app.notetaker.presentation.ui.components.PasswordDialog

@Composable
fun VerifyAndRemovePasswordDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
    isError: Boolean
) {
    PasswordDialog(
        title = "Введите текущий пароль, чтобы удалить его",
        dialogTitle = "Удалить пароль",
        onDismiss = onDismiss,
        onConfirm = onConfirm,
        isError = isError
    )
}