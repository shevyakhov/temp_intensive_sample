package ru.shift.android_intensive_sample.network

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import ru.shift.android_intensive_sample.details.LoanApi
import ru.shift.android_intensive_sample.details.LoanConverter
import ru.shift.android_intensive_sample.history.data.LoanHistoryApi
import ru.shift.android_intensive_sample.history.data.repository.LoanHistoryRepositoryImpl
import ru.shift.android_intensive_sample.history.domain.repository.LoanHistoryRepository
import ru.shift.android_intensive_sample.history.domain.usecase.LoanHistoryUseCase
import ru.shift.android_intensive_sample.history.presentation.LoanHistoryItemConverter
import ru.shift.android_intensive_sample.setSslSocketFactory
import java.util.concurrent.TimeUnit

private const val BASE_URL = "https://shift-intensive.ru/api/android/"
private const val CONNECT_TIMEOUT = 10L
private const val WRITE_TIMEOUT = 10L
private const val READ_TIMEOUT = 10L

object NetworkModule {

	private val converterFactory = Json.asConverterFactory("application/json; charset=UTF8".toMediaType())

	private val httpLoggingInterceptor = HttpLoggingInterceptor().apply {
		level = HttpLoggingInterceptor.Level.BODY
	}

	private val okHttpClient = OkHttpClient.Builder()
		.addInterceptor(httpLoggingInterceptor)
		.connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
		.readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
		.writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS)
		.setSslSocketFactory()
		.build()

	private val retrofit = Retrofit.Builder()
		.client(okHttpClient)
		.baseUrl(BASE_URL)
		.addConverterFactory(converterFactory)
		.build()

	private val loanHistoryApi: LoanHistoryApi = retrofit.create(LoanHistoryApi::class.java)
	val loanHistoryItemConverter: LoanHistoryItemConverter = LoanHistoryItemConverter()
	private val loanHistoryRepository: LoanHistoryRepository = LoanHistoryRepositoryImpl(loanHistoryApi)
	val loanHistoryUseCase: LoanHistoryUseCase = LoanHistoryUseCase(loanHistoryRepository)

	val loanApi: LoanApi = retrofit.create(LoanApi::class.java)
	val loanConverter: LoanConverter = LoanConverter()
}