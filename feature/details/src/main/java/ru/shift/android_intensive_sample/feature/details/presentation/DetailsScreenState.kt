package ru.shift.android_intensive_sample.feature.details.presentation

import ru.shift.android_intensive_sample.feature.details.domain.Loan

sealed interface DetailsScreenState {

	data object Initial : DetailsScreenState

	data object Loading : DetailsScreenState

	data class Content(val loan: Loan) : DetailsScreenState

	data class Error(val message: String) : DetailsScreenState
}