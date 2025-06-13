package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


//Обработка исключений, CoroutineExceptionHandler
fun example13() {
    val scope = CoroutineScope(Dispatchers.Default)

    val handler = CoroutineExceptionHandler { context, exception ->
        log("handled $exception")
    }

    scope.launch(handler) { //хендлер должен добавляться только на самом верхнем уровне
        Integer.parseInt("a")
    }
}