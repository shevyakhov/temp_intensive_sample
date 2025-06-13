package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private lateinit var job: Job

//Билдер async. Функция await
fun CoroutineScope.example7() {
    launch {
        log("parent coroutine, start")

        val deferred = async() {
            log("child coroutine, start")
            delay(1000)
            log("child coroutine, end")
            "async result"
        }

        log("parent coroutine, wait until child returns result")
        val result = deferred.await()
        log("parent coroutine, child returns: $result")

        log("parent coroutine, end")
    }
}