package ru.shift.android_intensive_sample.feature.details.data

import retrofit2.http.GET
import retrofit2.http.Path

interface LoanApi {

	@GET("loans/{loanId}")
	suspend fun getById(@Path("loanId") loanId: Long): LoanModel
}