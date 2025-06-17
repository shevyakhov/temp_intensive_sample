package ru.shift.android_intensive_sample.details

import kotlinx.serialization.Serializable

@Serializable
data class DetailsRoute(
	val loanId: Long,
)