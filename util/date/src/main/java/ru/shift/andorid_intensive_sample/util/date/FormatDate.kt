package ru.shift.andorid_intensive_sample.util.date

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun formatDate(date: LocalDateTime): String =
	date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withLocale(Locale.getDefault()))