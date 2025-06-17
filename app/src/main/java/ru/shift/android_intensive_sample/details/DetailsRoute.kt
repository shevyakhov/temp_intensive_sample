package ru.shift.android_intensive_sample.details

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data class DetailsRoute(
	val loanId: Long,
) : NavKey