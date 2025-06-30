package ru.shift.android_intensive_sample.feature.history.presentation

import ru.shift.android_intensive_sample.feature.history.domain.entity.LoanHistoryItem

sealed interface LoanHistoryState {

	data object Initial : LoanHistoryState

	data object Loading : LoanHistoryState

	data class Error(val message: String) : LoanHistoryState

	data class Content(val loans: List<LoanHistoryItem>, val searchState: SearchState) : LoanHistoryState
}

sealed interface SearchState {

	val query: String

	data class Found(
		override val query: String,
		val loans: List<LoanHistoryItem>,
	) : SearchState

	data class NotFound(override val query: String) : SearchState
}