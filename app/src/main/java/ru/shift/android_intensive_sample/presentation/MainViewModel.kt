package ru.shift.android_intensive_sample.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class MainViewModel : ViewModel() {

	val state = MutableStateFlow("")

	fun handlePasswordInput(password: String) {
		val filteredPassword = password.filter { it.isLetter() || it.isDigit() }
		state.value = filteredPassword
	}

	fun clearText() {
		state.value = ""
	}
}