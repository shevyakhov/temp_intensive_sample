package ru.shift.android_intensive_sample

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.shift.andorid_intensive_sample.R
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun formatBorrowerName(firstName: String, lastName: String): String =
	stringResource(id = R.string.history_name_pattern, lastName, firstName.take(1))

fun formatDate(date: LocalDateTime): String =
	date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withLocale(Locale.getDefault()))