package ru.shift.android_intensive_sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import ru.shift.android_intensive_sample.history.LoanHistoryScreen
import ru.shift.android_intensive_sample.ui.theme.AndoridintensivesampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndoridintensivesampleTheme {
                Scaffold { innerPadding ->
                    LoanHistoryScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}