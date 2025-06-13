package ru.shift.android_intensive_sample.examples

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//Dispatcher IO
fun example10() {
    val scope = CoroutineScope(Dispatchers.IO)

    repeat(8) {
        scope.launch {
            log("coroutine $it, start")
            delay(100)
            log("coroutine $it, end")
        }
    }
}