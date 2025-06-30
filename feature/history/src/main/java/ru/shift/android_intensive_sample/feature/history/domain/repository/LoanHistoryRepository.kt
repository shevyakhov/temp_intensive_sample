package ru.shift.android_intensive_sample.feature.history.domain.repository

import ru.shift.android_intensive_sample.feature.history.domain.entity.LoanHistoryItem

interface LoanHistoryRepository {

	suspend fun get(): List<LoanHistoryItem>
}