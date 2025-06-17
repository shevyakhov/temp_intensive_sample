package ru.shift.android_intensive_sample

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.data.LoanStatus
import java.text.NumberFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun formatAmountText(amount: Long): String {
    val numberFormatter = NumberFormat.getNumberInstance(Locale.getDefault())
    return numberFormatter.format(amount) + stringResource(R.string.ruble)
}

@Composable
fun formatLoanStatus(status: LoanStatus): String =
    when (status) {
        LoanStatus.APPROVED   -> stringResource(R.string.approved)
        LoanStatus.REGISTERED -> stringResource(R.string.registered)
        LoanStatus.REJECTED   -> stringResource(R.string.rejected)
    }

@Composable
fun formatBorrowerName(firstName: String, lastName: String): String =
    stringResource(id = R.string.history_name_pattern, lastName, firstName.take(1))

fun formatDate(date: LocalDateTime): String =
    date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withLocale(Locale.getDefault()))