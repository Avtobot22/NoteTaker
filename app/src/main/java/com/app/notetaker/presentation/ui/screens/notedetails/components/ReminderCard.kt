package com.app.notetaker.presentation.ui.screens.notedetails.components

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.widget.DatePicker
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.app.notetaker.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun ReminderCard(
    reminderTime: Long?,
    onSetReminder: (Long) -> Unit,
    onClearReminder: () -> Unit
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
        border = BorderStroke(
            2.dp,
            MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = stringResource(R.string.reminder),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                if (reminderTime != null) {
                    val formattedDate =
                        SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
                            .format(Date(reminderTime))
                    Text(text = formattedDate, style = MaterialTheme.typography.bodyMedium)
                } else {
                    Text(
                        text = stringResource(R.string.no_reminder_set),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            if (reminderTime != null) {
                IconButton(
                    onClick = onClearReminder,
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = stringResource(R.string.clear_reminder)
                    )
                }
            } else {
                Button(
                    onClick = toShowDatePicker(
                        reminderTime,
                        context,
                        calendar,
                        onSetReminder
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                ) {
                    Text(text = stringResource(R.string.set_reminder))
                }
            }
        }
    }
}

@Composable
private fun toShowDatePicker(
    reminderTime: Long?,
    context: Context,
    calendar: Calendar,
    onSetReminder: (Long) -> Unit
): () -> Unit {
    val showDatePicker = {
        val currentDateTime = Calendar.getInstance()
        if (reminderTime != null) {
            currentDateTime.timeInMillis = reminderTime
        }

        DatePickerDialog(
            context,
            { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
                calendar[Calendar.YEAR] = year
                calendar[Calendar.MONTH] = month
                calendar[Calendar.DAY_OF_MONTH] = dayOfMonth
                TimePickerDialog(
                    context,
                    { _, hourOfDay: Int, minute: Int ->
                        calendar[Calendar.HOUR_OF_DAY] = hourOfDay
                        calendar[Calendar.MINUTE] = minute
                        onSetReminder(calendar.timeInMillis)
                    },
                    currentDateTime[Calendar.HOUR_OF_DAY],
                    currentDateTime[Calendar.MINUTE],
                    false
                ).show()
            },
            currentDateTime[Calendar.YEAR],
            currentDateTime[Calendar.MONTH],
            currentDateTime[Calendar.DAY_OF_MONTH]
        ).show()
    }
    return showDatePicker
}