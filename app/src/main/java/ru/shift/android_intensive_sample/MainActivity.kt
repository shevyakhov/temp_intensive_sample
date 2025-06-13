package ru.shift.android_intensive_sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import ru.shift.android_intensive_sample.examples.example1
import ru.shift.android_intensive_sample.examples.example10
import ru.shift.android_intensive_sample.examples.example11
import ru.shift.android_intensive_sample.examples.example12
import ru.shift.android_intensive_sample.examples.example13
import ru.shift.android_intensive_sample.examples.example2
import ru.shift.android_intensive_sample.examples.example3
import ru.shift.android_intensive_sample.examples.example4
import ru.shift.android_intensive_sample.examples.example5
import ru.shift.android_intensive_sample.examples.example6
import ru.shift.android_intensive_sample.examples.example7
import ru.shift.android_intensive_sample.examples.example8
import ru.shift.android_intensive_sample.examples.example9
import ru.shift.android_intensive_sample.ui.theme.AndoridintensivesampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndoridintensivesampleTheme {
                LaunchedEffect(Unit) {
                    example1() //Поведение корутин относительно главного потока
                    //example2() //Поведение корутин относительно главного потока (несколько корутин)
                    //example3() //Отмена корутин через job
                    //example4() //Билдер launch. Функция join
                    //example5() //Билдер launch. Параллельная работа
                    //example6() //Билдер launch. Lazy
                    //example7() //Билдер async. Функция await
                    //example8() //Билдер async. Параллельная работа
                    //example9() //Dispatcher Default //Dispatcher IO
                    //example10() //Dispatcher IO
                    //example11() //Обработка исключений (не пойманное исключение)
                    //example12() //Обработка исключений
                    //example13() //Обработка исключений, CoroutineExceptionHandler
                }
            }
        }
    }
}