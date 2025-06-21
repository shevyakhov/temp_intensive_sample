package ru.shift.android_intensive_sample.history

import retrofit2.http.GET

interface LoanHistoryApi {

	@GET("loans")
	suspend fun getAll(): List<LoanHistoryItemModel>
}