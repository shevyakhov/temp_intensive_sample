package ru.shift.android_intensive_sample.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.shift.android_intensive_sample.ui.theme.AndoridintensivesampleTheme

@Composable
fun StateHoistingScreen(
) {
    StateHoistingExample()
}

@Composable
fun StateHoistingExample(
) {
    var text by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(20.dp)) {
        Text(
            "Password Checker",
            fontSize = 30.sp,
            modifier = Modifier.padding(bottom = 20.dp),
            fontWeight = FontWeight.Bold
        )

        Password(text, onTextChanged = { newValue ->
            text = newValue.take(20)
        })

        Button(
            enabled = text.isNotEmpty(),
            onClick = { text = "" },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 140.dp)
        ) {
            Text("Next")
        }
    }
}

@Composable
private fun Password(text: String, onTextChanged: (String) -> Unit) {
    val progress = minOf(text.length / 20f, 1f)

    EditText(text, onTextChanged = onTextChanged)

    ProgressBar(
        progress = progress
    )

    Spacer(Modifier.height(2.dp))

    val message = when {
        progress > 0.8f -> "Strong Password"
        progress > 0.45f -> ""
        progress > 0 -> "Weak password"
        else -> ""
    }

    Text(
        text = message,
        color = if (progress > 0.8f) Color.Blue else Color.Red,
        modifier = Modifier
            .height(50.dp)
            .fillMaxWidth(),
    )

}

@Composable
fun ProgressBar(progress: Float) {
    LinearProgressIndicator(
        modifier = Modifier.fillMaxWidth(),
        progress = { progress }
    )
}

@Composable
fun EditText(text: String, onTextChanged: (String) -> Unit) {
    TextField(
        textStyle = MaterialTheme.typography.bodyMedium,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface),
        value = text,
        onValueChange = onTextChanged
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewStateHoistingExample() {
    AndoridintensivesampleTheme {
        StateHoistingExample()
    }
}