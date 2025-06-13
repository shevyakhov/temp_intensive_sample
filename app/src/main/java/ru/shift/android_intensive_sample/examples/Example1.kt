package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Поведение корутин относительно главного потока
fun CoroutineScope.example1() {
    log("example1, start")
    launch {
        log("coroutine, start")
        delay(1000)
        log("coroutine, end")
    }
    log("example1, end")
}