package ru.shift.android_intensive_sample.feature.history.domain.usecase

import ru.shift.android_intensive_sample.feature.history.domain.entity.LoanHistoryItem

class GetFilteredLoansUseCase {

	operator fun invoke(query: String, loans: List<LoanHistoryItem>): List<LoanHistoryItem> =
		loans.filter {
			it.firstName.contains(query, ignoreCase = true) ||
				it.lastName.contains(query, ignoreCase = true)
		}
}