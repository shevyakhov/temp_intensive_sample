package ru.shift.android_intensive_sample.history.data.repository

import ru.shift.android_intensive_sample.history.data.LoanHistoryApi
import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItemModel
import ru.shift.android_intensive_sample.history.domain.repository.LoanHistoryRepository

class LoanHistoryRepositoryImpl(
	private val dataSource: LoanHistoryApi
) : LoanHistoryRepository {

	override suspend fun get(): List<LoanHistoryItemModel> =
		dataSource.getAll()
}