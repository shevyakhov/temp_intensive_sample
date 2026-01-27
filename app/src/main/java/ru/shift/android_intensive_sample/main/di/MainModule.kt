package ru.shift.android_intensive_sample.main.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.shift.android_intensive_sample.main.presentation.MainViewModel

val mainModule = module {
	viewModelOf(::MainViewModel)
}