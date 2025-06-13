package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//Билдер launch. Параллельная работа
fun CoroutineScope.example5() {
    launch {
        log("parent coroutine, start")
        val job = launch {
            log("child coroutine1, start")
            delay(1000)
            log("child coroutine1, end")
        }
        val job2 = launch {
            log("child coroutine2, start")
            delay(1500)
            log("child coroutine2, end")
        }
        log("parent coroutine, wait until children complete")
        job.join()
        job2.join()
        log("parent coroutine, end")
    }
}