package ru.shift.android_intensive_sample.history

import retrofit2.http.GET
import ru.shift.android_intensive_sample.data.LoanHistoryItem

interface LoanHistoryApi {

	@GET("loans")
	suspend fun getAll(): List<LoanHistoryItemModel>
}