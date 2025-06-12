package ru.shift.android_intensive_sample.history

fun findLoans(query: String, state: LoanHistoryState): LoanHistoryState {
    val foundLoans = state.loans.filter {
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

    return state.copy(searchState = newSearchState)
}