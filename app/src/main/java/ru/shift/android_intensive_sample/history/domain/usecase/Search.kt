package ru.shift.android_intensive_sample.history.domain.usecase

import ru.shift.android_intensive_sample.data.LoanHistoryItem
import ru.shift.android_intensive_sample.history.presentation.SearchState

fun findLoans(query: String, loans: List<LoanHistoryItem>): SearchState {
	val foundLoans = loans.filter {
		it.firstName.contains(query, ignoreCase = true) ||
			it.lastName.contains(query, ignoreCase = true)
	}

	val newSearchState = if (foundLoans.isEmpty()) {
		SearchState.NotFound(query)
	} else {
		SearchState.Found(
			query = query,
			loans = foundLoans,
		)
	}

	return newSearchState
}