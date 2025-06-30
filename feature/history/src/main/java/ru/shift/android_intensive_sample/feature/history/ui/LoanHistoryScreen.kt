package ru.shift.android_intensive_sample.history.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.shift.andorid_intensive_sample.feature.history.R
import ru.shift.android_intensive_sample.component.progress.FullScreenProgressIndicator
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryState
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryViewModel

@Composable
fun LoanHistoryScreen(
	loanHistoryViewModel: LoanHistoryViewModel,
	onItemClick: (loanId: Long) -> Unit,
	modifier: Modifier = Modifier
) {
	val state by loanHistoryViewModel.state.observeAsState(LoanHistoryState.Loading)

	LaunchedEffect(Unit) {
		loanHistoryViewModel.loadData()
	}

	Column(modifier = modifier.fillMaxSize()) {
		Title()

		when (val currentState = state) {
			is LoanHistoryState.Initial,
			is LoanHistoryState.Loading -> FullScreenProgressIndicator()

			is LoanHistoryState.Content -> LoanHistoryContent(
				state = currentState,
				onItemClick = onItemClick,
				onSearchValueChange = { loanHistoryViewModel.searchLoans(it) }
			)

			is LoanHistoryState.Error   -> LoanHistoryError(
				message = currentState.message,
				onRetry = { loanHistoryViewModel.loadData() }
			)
		}
	}
}

@Composable
private fun Title() {
	Text(
		text = stringResource(R.string.history_title),
		style = MaterialTheme.typography.titleLarge,
		modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp),
	)
}