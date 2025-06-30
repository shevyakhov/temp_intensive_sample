package ru.shift.android_intensive_sample.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.shift.andorid_intensive_sample.component.theme.AndoridintensivesampleTheme
import ru.shift.android_intensive_sample.MainScreen

class MainActivity : ComponentActivity() {

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()

		setContent {
			AndoridintensivesampleTheme {
				MainScreen()
			}
		}
	}
}