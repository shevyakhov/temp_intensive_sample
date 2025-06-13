package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//Поведение корутин относительно главного потока (несколько корутин)
fun CoroutineScope.example2() {
    log("example2, start")
    launch {
        log("coroutine, start")
        delay(1000)
        log("coroutine, end")
    }
    log("example2, middle")
    launch {
        log("coroutine2, start")
        delay(1500)
        log("coroutine2, end")
    }
    log("example2, end")
}