package ru.shift.android_intensive_sample.history.presentation

import ru.shift.android_intensive_sample.data.LoanHistoryItem
import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItemModel

class LoanHistoryItemConverter {

	fun convert(model: LoanHistoryItemModel): LoanHistoryItem =
		LoanHistoryItem(
			id = model.id,
			firstName = model.firstName,
			lastName = model.lastName,
			amount = model.amount,
			percent = model.percent,
			status = model.status,
		)
}