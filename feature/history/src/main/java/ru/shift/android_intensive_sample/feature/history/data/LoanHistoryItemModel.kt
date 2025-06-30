package ru.shift.android_intensive_sample.feature.history.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.shift.android_intensive_sample.shared.loan.domain.entity.LoanStatus

@Serializable
data class LoanHistoryItemModel(
	val id: Long,
	@SerialName("first_name")
	val firstName: String,
	@SerialName("last_name")
	val lastName: String,
	val amount: Long,
	val percent: Double,
	val status: LoanStatus,
)