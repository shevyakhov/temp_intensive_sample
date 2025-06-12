package ru.shift.android_intensive_sample.history

import ru.shift.android_intensive_sample.data.LoanHistoryItem

data class LoanHistoryState(
    val loans: List<LoanHistoryItem>,
    val searchState: SearchState,
)

sealed interface SearchState {

    val query: String

    data class Found(
        override val query: String,
        val loans: List<LoanHistoryItem>,
    ) : SearchState

    data class NotFound(override val query: String) : SearchState
}