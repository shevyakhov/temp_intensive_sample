package ru.shift.android_intensive_sample.feature.history.domain.entity

import ru.shift.android_intensive_sample.shared.loan.domain.entity.LoanStatus

data class LoanHistoryItem(
	val id: Long,
	val firstName: String,
	val lastName: String,
	val amount: Long,
	val percent: Double,
	val status: LoanStatus,
)
