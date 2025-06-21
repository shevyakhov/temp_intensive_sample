package ru.shift.android_intensive_sample.history.data

import retrofit2.http.GET
import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItemModel

interface LoanHistoryApi {

	@GET("loans")
	suspend fun getAll(): List<LoanHistoryItemModel>
}