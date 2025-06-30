package ru.shift.android_intensive_sample.feature.history.ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import ru.shift.andorid_intensive_sample.shared.loan.R

@Composable
fun LoanHistoryError(message: String, onRetry: () -> Unit) {
	AlertDialog(
		onDismissRequest = {},
		title = { Text(text = stringResource(id = R.string.error_title)) },
		text = { Text(text = message) },
		confirmButton = {
			Button(onClick = onRetry) {
				Text(text = stringResource(id = R.string.error_try_again))
			}
		},
		modifier = Modifier,
	)
}