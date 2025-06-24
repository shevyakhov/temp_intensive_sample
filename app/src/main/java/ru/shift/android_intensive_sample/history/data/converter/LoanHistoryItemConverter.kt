package ru.shift.android_intensive_sample.history.data.converter

import ru.shift.android_intensive_sample.history.data.LoanHistoryItemModel
import ru.shift.android_intensive_sample.history.domain.entity.LoanHistoryItem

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