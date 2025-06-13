package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//Билдер launch. Функция join
fun CoroutineScope.example4() {
    launch {
        log("parent coroutine, start")
        val job = launch {
            log("child coroutine, start")
            delay(1000)
            log("child coroutine, end")
        }
        log("parent coroutine, wait until child completes")
        job.join()
        log("parent coroutine, end")
    }
}