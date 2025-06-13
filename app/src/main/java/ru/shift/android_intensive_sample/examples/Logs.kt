package ru.shift.android_intensive_sample.examples

import android.util.Log

fun log(text: String) {
    val threadName = Thread.currentThread().name
    Log.d("coroutines", "$text [$threadName]")
}