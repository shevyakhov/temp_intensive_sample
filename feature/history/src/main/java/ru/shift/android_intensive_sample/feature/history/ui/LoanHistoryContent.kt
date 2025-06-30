package ru.shift.android_intensive_sample.history.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.shift.andorid_intensive_sample.feature.history.R
import ru.shift.android_intensive_sample.feature.history.ui.formatBorrowerName
import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItem
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryState
import ru.shift.android_intensive_sample.history.presentation.SearchState
import ru.shift.android_intensive_sample.shared.loan.ui.formatAmountText
import ru.shift.android_intensive_sample.shared.loan.ui.formatLoanStatus

@Composable
fun LoanHistoryContent(state: LoanHistoryState.Content, onItemClick: (loanId: Long) -> Unit, onSearchValueChange: (String) -> Unit) {
	Search(
		text = state.searchState.query,
		onValueChange = onSearchValueChange,
	)

	when (val searchState = state.searchState) {
		is SearchState.Found    -> LoanHistoryList(onItemClick = onItemClick, loanHistoryItems = searchState.loans)
		is SearchState.NotFound -> NotFoundText()
	}
}

@Composable
private fun Search(
	text: String = "",
	onValueChange: (String) -> Unit = {},
) {
	OutlinedTextField(
		value = text,
		onValueChange = onValueChange,
		label = {
			Text(text = stringResource(R.string.history_search))
		},
		modifier = Modifier
			.fillMaxWidth()
			.padding(vertical = 8.dp, horizontal = 16.dp),
	)
}

@Composable
private fun LoanHistoryList(onItemClick: (loanId: Long) -> Unit, loanHistoryItems: List<LoanHistoryItem> = emptyList()) {
	LazyColumn(modifier = Modifier.fillMaxHeight()) {
		items(loanHistoryItems) { item ->
			LoanHistoryListItem(item = item, onClick = onItemClick)
		}
	}
}

@Composable
private fun LoanHistoryListItem(item: LoanHistoryItem, onClick: (loanId: Long) -> Unit) {
	Column(
		Modifier
			.fillMaxWidth()
			.padding(vertical = 8.dp, horizontal = 16.dp)
			.clickable { onClick(item.id) }
	) {
		Row(
			modifier = Modifier.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
		) {
			Text(
				text = formatBorrowerName(firstName = item.firstName, lastName = item.lastName),
				style = MaterialTheme.typography.bodyLarge,
			)
			Text(
				text = formatLoanStatus(status = item.status),
				style = MaterialTheme.typography.bodyLarge,
			)
		}
		Text(
			text = stringResource(
				R.string.history_amount_with_percent_pattern,
				formatAmountText(amount = item.amount),
				item.percent,
			),
			style = MaterialTheme.typography.bodyMedium,
		)
	}
}

@Composable
private fun NotFoundText() {
	Box(
		modifier = Modifier
			.fillMaxSize()
			.padding(horizontal = 16.dp),
		contentAlignment = Alignment.Center,
	) {
		Text(
			text = stringResource(R.string.history_search_not_found),
			style = MaterialTheme.typography.bodyLarge,
		)
	}
}