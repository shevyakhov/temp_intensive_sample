package ru.shift.android_intensive_sample.navigation.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.binds
import org.koin.dsl.module
import ru.shift.android_intensive_sample.feature.details.presentation.DetailsRouter
import ru.shift.android_intensive_sample.feature.history.presentation.HistoryRouter
import ru.shift.android_intensive_sample.main.presentation.MainRouter
import ru.shift.android_intensive_sample.navigation.GlobalRouter
import ru.shift.android_intensive_sample.navigation.GlobalRouterImpl
import ru.shift.android_intensive_sample.navigation.NavControllerHolder
import ru.shift.android_intensive_sample.navigation.feature.DetailsRouterImpl
import ru.shift.android_intensive_sample.navigation.feature.HistoryRouterImpl
import ru.shift.android_intensive_sample.navigation.feature.MainRouterImpl

val navigationModule = module {
	singleOf(::GlobalRouterImpl) binds arrayOf(GlobalRouter::class, NavControllerHolder::class)

	singleOf(::HistoryRouterImpl) bind HistoryRouter::class
	singleOf(::DetailsRouterImpl) bind DetailsRouter::class
	singleOf(::MainRouterImpl) bind MainRouter::class
}