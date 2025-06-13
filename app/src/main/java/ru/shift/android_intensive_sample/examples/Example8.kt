package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//Билдер async. Параллельная работа
fun CoroutineScope.example8() {
    launch {
        log("parent coroutine, start")
        val data = async { getData() }
        val data2 = async { getData2() }
        log("parent coroutine, wait until children return result")
        val result = "${data.await()}, ${data2.await()}"
        log("parent coroutine, children returned: $result")
        log("parent coroutine, end")
    }
}

private suspend fun getData(): String {
    delay(1000)
    return "data"
}

private suspend fun getData2(): String {
    delay(1500)
    return "data2"
}