package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private lateinit var job: Job

//Билдер launch. Lazy
fun CoroutineScope.example6() {
    onRun()
    onRun2()
}

private fun CoroutineScope.onRun() {
    log("onRun, start")
    job = launch(start = CoroutineStart.LAZY) {
        log("coroutine, start")
        delay(1000)
        log("coroutine, end")
    }
    log("onRun, end")
}

private fun onRun2() {
    log("onRun2, start")
    job.start()
    log("onRun2, end")
}