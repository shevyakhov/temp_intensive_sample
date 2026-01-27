package ru.shift.android_intensive_sample.navigation

interface GlobalRouter {

	fun open(route: Any)

	fun openPoppingAllPrevious(route: Any)

	fun pop()
}