package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

//Обработка исключений
fun CoroutineScope.example12() {
    log("example12 start")
    launch {
        try {
            Integer.parseInt("a")
        } catch (e: Exception) {
            log("exception $e")
        }
    }
    log("example11 end")
}