package ru.shift.android_intensive_sample.history.domain.repository

import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItemModel

interface LoanHistoryRepository {

	suspend fun get(): List<LoanHistoryItemModel>
}