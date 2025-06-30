package ru.shift.android_intensive_sample.feature.details

import kotlinx.serialization.Serializable

@Serializable
data class DetailsRoute(
	val loanId: Long,
)