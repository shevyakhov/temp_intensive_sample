package ru.shift.android_intensive_sample.presentation

import ru.shift.andorid_intensive_sample.R

data class User(
	val name: String,
	val pictureRes: Int,
	val isOnline: Boolean
)

val users = listOf(
	User(
		name = "Tom Hanks",
		pictureRes = R.drawable.ic_android,
		isOnline = true
	),
	User(
		name = "Robin Banks",
		pictureRes = R.drawable.ic_person,
		isOnline = true
	),
	User(
		name = "John Ingoff",
		pictureRes = R.drawable.ic_android,
		isOnline = true
	),
	User(
		name = "Jack Ingoff",
		pictureRes = R.drawable.ic_person,
		isOnline = false
	),
	User(
		name = "Hugh G. Rection",
		pictureRes = R.drawable.ic_android,
		isOnline = false
	),
	User(
		name = "Justin Case",
		pictureRes = R.drawable.ic_person,
		isOnline = true
	),
)