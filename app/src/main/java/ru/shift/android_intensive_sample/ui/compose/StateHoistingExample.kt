package ru.shift.android_intensive_sample.ui.compose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.shift.android_intensive_sample.presentation.MainViewModel
import ru.shift.android_intensive_sample.ui.theme.AndoridintensivesampleTheme

@Composable
fun StateHoistingScreen(
    viewModel: MainViewModel
) {
    val state = viewModel.state.collectAsState()

    StateHoistingExample(
        text = state.value,
        onTextChanged = viewModel::handlePasswordInput,
        onButtonClick = viewModel::clearText
    )
}

@Composable
fun StateHoistingExample(
    text: String,
    onTextChanged: (String) -> Unit,
    onButtonClick: () -> Unit
) {
    Column(modifier = Modifier.padding(20.dp)) {
        Text(
            "Password Checker",
            fontSize = 30.sp,
            modifier = Modifier.padding(bottom = 20.dp),
            fontWeight = FontWeight.Bold
        )

        Password(text, onTextChanged = onTextChanged)

        val isEnabled = text.isNotEmpty()
        val animatedScale by animateFloatAsState(
            targetValue = if (isEnabled) 1f else 0.95f,
            animationSpec = tween(durationMillis = 300), label = "buttonScale"
        )
        val animatedAlpha by animateFloatAsState(
            targetValue = if (isEnabled) 1f else 0.5f,
            animationSpec = tween(durationMillis = 300), label = "buttonAlpha"
        )
        Button(
            enabled = isEnabled,
            onClick = onButtonClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 140.dp)
                .graphicsLayer {
                    alpha = animatedAlpha
                    scaleX = animatedScale
                    scaleY = animatedScale
                }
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

    val isVisible = progress > 0 && progress < 0.4f || progress > 0.85f && progress <= 1
    Box(modifier = Modifier.height(50.dp)) {
        AnimatedVisibility(
            visible = isVisible,
            enter = fadeIn(tween(300)) + slideInHorizontally(),
            exit = fadeOut(tween(200)) + slideOutHorizontally { it / 2 }
        ) {
            val message = when {
                progress > 0.8f -> "Strong Password"
                progress > 0.45f -> ""
                progress > 0 -> "Weak password"
                else -> ""
            }
            
            Text(
                text = message,
                color = if (progress > 0.75f) Color.Blue else Color.Red,
                modifier = Modifier
                    .fillMaxWidth(),
            )
        }
    }
}

@Composable
fun ProgressBar(progress: Float) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(
            durationMillis = 500,
            easing = FastOutSlowInEasing
        ), label = "progressAnimation"
    )
    LinearProgressIndicator(
        modifier = Modifier.fillMaxWidth(),
        progress = { animatedProgress }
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
        StateHoistingExample(
            text = "",
            onTextChanged = {},
            onButtonClick = {}
        )
    }
}