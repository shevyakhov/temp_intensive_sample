package ru.shift.android_intensive_sample.feature.details.data

import ru.shift.android_intensive_sample.feature.details.domain.Loan

class LoanConverter {

	fun convert(model: LoanModel): Loan =
		Loan(
			id = model.id,
			firstName = model.firstName,
			lastName = model.lastName,
			amount = model.amount,
			percent = model.percent,
			status = model.status,
			phone = model.phone,
			issueDate = model.issueDate,
			monthPeriod = model.monthPeriod,
		)
}