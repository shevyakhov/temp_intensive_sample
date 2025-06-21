package ru.shift.android_intensive_sample.history.di

import ru.shift.android_intensive_sample.history.data.LoanHistoryApi
import ru.shift.android_intensive_sample.history.data.repository.LoanHistoryRepositoryImpl
import ru.shift.android_intensive_sample.history.domain.repository.LoanHistoryRepository
import ru.shift.android_intensive_sample.history.domain.usecase.LoanHistoryUseCase
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryItemConverter
import ru.shift.android_intensive_sample.network.NetworkModule.retrofit

object LoanHistoryProvider {

	private val loanHistoryApi: LoanHistoryApi = retrofit.create(LoanHistoryApi::class.java)
	private val loanHistoryRepository: LoanHistoryRepository = LoanHistoryRepositoryImpl(loanHistoryApi)
	val loanHistoryUseCase: LoanHistoryUseCase = LoanHistoryUseCase(loanHistoryRepository)

	val loanHistoryItemConverter: LoanHistoryItemConverter = LoanHistoryItemConverter()
}