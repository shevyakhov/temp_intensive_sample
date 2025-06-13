package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//Обработка исключений (не пойманное исключение)
fun CoroutineScope.example11() {
    log("example11 start")
    try {
        launch {
            Integer.parseInt("a") //исключение не будет поймано
        }
    } catch (e: Exception) {
        log("error $e")
    }
    log("example11 end")
}