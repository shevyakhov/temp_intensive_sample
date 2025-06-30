package ru.shift.android_intensive_sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ru.shift.android_intensive_sample.ui.compose.StateHoistingScreen
import ru.shift.android_intensive_sample.ui.theme.AndoridintensivesampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndoridintensivesampleTheme {
                StateHoistingScreen()
            }
        }
    }
}