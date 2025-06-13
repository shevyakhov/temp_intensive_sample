package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private lateinit var job: Job

//Отмена корутин через job
suspend fun CoroutineScope.example3() {
    log("example3, start")
    job = launch {
        log("coroutine, start")
        var x = 0
        while (x < 5) {
            delay(1000)
            log("coroutine, ${x++}")
        }
        log("coroutine, end")
    }
    log("example3, end")

    delay(3000)
    log("onCancel")
    job.cancel()
}