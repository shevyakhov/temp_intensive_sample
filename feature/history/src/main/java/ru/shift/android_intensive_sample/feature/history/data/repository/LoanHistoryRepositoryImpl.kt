package ru.shift.android_intensive_sample.feature.history.data.repository

import ru.shift.android_intensive_sample.feature.history.data.LoanHistoryApi
import ru.shift.android_intensive_sample.feature.history.data.converter.LoanHistoryItemConverter
import ru.shift.android_intensive_sample.feature.history.domain.entity.LoanHistoryItem
import ru.shift.android_intensive_sample.feature.history.domain.repository.LoanHistoryRepository

class LoanHistoryRepositoryImpl(
	private val dataSource: LoanHistoryApi,
	private val loanHistoryItemConverter: LoanHistoryItemConverter,
) : LoanHistoryRepository {

	override suspend fun get(): List<LoanHistoryItem> =
		dataSource.getAll().map { loanHistoryItemConverter.convert(it) }
}