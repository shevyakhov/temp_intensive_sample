package ru.shift.android_intensive_sample.shared.loan.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.res.stringResource
import ru.shift.andorid_intensive_sample.shared.loan.R
import java.text.NumberFormat

@Composable
fun formatAmountText(amount: Long): String {
	val numberFormatter = NumberFormat.getNumberInstance(LocalLocale.current.platformLocale)
	return numberFormatter.format(amount) + stringResource(R.string.ruble)
}