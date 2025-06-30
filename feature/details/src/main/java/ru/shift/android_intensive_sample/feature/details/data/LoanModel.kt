package ru.shift.android_intensive_sample.feature.details.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.shift.android_intensive_sample.shared.loan.domain.entity.LoanStatus
import java.time.LocalDateTime

@Serializable
data class LoanModel(
	val id: Long,
	@SerialName("first_name")
	val firstName: String,
	@SerialName("last_name")
	val lastName: String,
	val amount: Long,
	val percent: Double,
	val status: LoanStatus,
	val phone: String,
	@SerialName("date")
	@Serializable(LocalDateTimeSerializer::class)
	val issueDate: LocalDateTime,
	@SerialName("period")
	val monthPeriod: Int,
)