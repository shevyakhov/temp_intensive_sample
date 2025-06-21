package ru.shift.android_intensive_sample.details

sealed interface DetailsScreenState {

	data object Loading : DetailsScreenState

	data class Content(val loan: Loan) : DetailsScreenState

	data class Error(val message: String) : DetailsScreenState
}