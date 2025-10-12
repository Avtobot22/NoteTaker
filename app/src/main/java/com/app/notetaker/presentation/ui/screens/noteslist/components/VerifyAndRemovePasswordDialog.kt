package com.app.notetaker.presentation.ui.screens.noteslist.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.app.notetaker.R
import com.app.notetaker.presentation.ui.components.PasswordDialog

@Composable
fun VerifyAndRemovePasswordDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
    isError: Boolean
) {
    PasswordDialog(
        title = stringResource(R.string.please_enter_your_password),
        dialogTitle = stringResource(R.string.delete_password),
        onDismiss = onDismiss,
        onConfirm = onConfirm,
        isError = isError
    )
}