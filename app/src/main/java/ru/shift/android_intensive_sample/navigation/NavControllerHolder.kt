package ru.shift.android_intensive_sample.navigation

import androidx.navigation.NavController

interface NavControllerHolder {

	fun setNavController(navController: NavController)

	fun clearNavController()
}