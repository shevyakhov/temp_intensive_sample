package ru.shift.android_intensive_sample.history.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import ru.shift.andorid_intensive_sample.R
import ru.shift.android_intensive_sample.data.LoanHistoryItem
import ru.shift.android_intensive_sample.history.di.LoanHistoryProvider
import ru.shift.android_intensive_sample.history.domain.usecase.findLoans
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryState
import ru.shift.android_intensive_sample.main.FullScreenProgressIndicator

@Composable
fun LoanHistoryScreen(onItemClick: (loanId: Long) -> Unit, modifier: Modifier = Modifier) {
	var state: LoanHistoryState by remember { mutableStateOf(LoanHistoryState.Loading) }
	val coroutineScope = rememberCoroutineScope()

	// Действие при запуске экрана
	LaunchedEffect(Unit) {
		state = LoanHistoryState.Loading
		try {
			val loanHistoryItems = getLoanHistoryItems()
			state = LoanHistoryState.Content(
				loans = loanHistoryItems,
				searchState = findLoans(query = "", loanHistoryItems)
			)
		} catch (e: Exception) {
			state = LoanHistoryState.Error(message = e.message.orEmpty())
		}
	}

	Column(
		modifier = modifier
			.fillMaxSize()
			.background(MaterialTheme.colorScheme.background)
	) {
		Title()

		when (val currentState = state) {

			LoanHistoryState.Loading -> FullScreenProgressIndicator()

			is LoanHistoryState.Content -> LoanHistoryContent(
				state = currentState,
				onItemClick = onItemClick,
				onSearchValueChange = { newQuery ->
					state = currentState.copy(searchState = findLoans(newQuery, currentState.loans))
				}
			)

			is LoanHistoryState.Error -> LoanHistoryError(
				message = currentState.message,
				onRetry = {
					coroutineScope.launch {
						state = LoanHistoryState.Loading
						try {
							val loanHistoryItems = getLoanHistoryItems()
							state = LoanHistoryState.Content(
								loans = loanHistoryItems,
								searchState = findLoans(query = "", loanHistoryItems)
							)
						} catch (e: Exception) {
							state = LoanHistoryState.Error(message = e.message.orEmpty())
						}
					}
				}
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

private suspend fun getLoanHistoryItems(): List<LoanHistoryItem> {
	val loanHistoryItemModels = LoanHistoryProvider.getLoanHistoryUseCase()
	return loanHistoryItemModels.map(LoanHistoryProvider.loanHistoryItemConverter::convert)
}