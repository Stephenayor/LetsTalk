package com.example.letstalk.features.onboarding.presentation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlin.time.Duration.Companion.milliseconds

private val LightBlue = Color(0xFFD6EBFA)

private val MidBlue = Color(0xFF4A9FE8)
private val DarkBlue = Color(0xFF1E5FA8)
private val GrayBubble = Color(0xFFCBD5E0)

enum class OnboardingLoadingState {
    START,      // both bubbles light gray/blue, no underlines
    MIDDLE,     // gradient applied, no underlines
    MIDDLE_2    // full color + underlines visible
}

@Composable
fun OnboardingLoadingScreen(
    modifier: Modifier = Modifier
) {
    var state by remember { mutableStateOf(OnboardingLoadingState.START) }

    // Auto-cycle through states (remove this LaunchedEffect if you want manual control)
    LaunchedEffect(Unit) {
        while (true) {
            state = OnboardingLoadingState.START
            delay(600.milliseconds)
            state = OnboardingLoadingState.MIDDLE
            delay(600.milliseconds)
            state = OnboardingLoadingState.MIDDLE_2
            delay(3000.milliseconds)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ChatBubbleIcon(state = state)

            Spacer(modifier = Modifier.height(40.dp))

            UnderlineLoader(visible = state == OnboardingLoadingState.MIDDLE_2)
        }
    }
}

@Composable
private fun ChatBubbleIcon(state: OnboardingLoadingState) {
    // Animate colors smoothly between states
    val backBubbleColor by animateColorAsState(
        targetValue = when (state) {
            OnboardingLoadingState.START -> LightBlue
            OnboardingLoadingState.MIDDLE -> LightBlue
            OnboardingLoadingState.MIDDLE_2 -> Color(0xFF7EC3F0)
        },
        animationSpec = tween(durationMillis = 500),
        label = "backBubble"
    )

    val frontBubbleColor by animateColorAsState(
        targetValue = when (state) {
            OnboardingLoadingState.START -> GrayBubble
            OnboardingLoadingState.MIDDLE -> DarkBlue
            OnboardingLoadingState.MIDDLE_2 -> DarkBlue
        },
        animationSpec = tween(durationMillis = 500),
        label = "frontBubble"
    )

    Box(
        modifier = Modifier.size(width = 130.dp, height = 100.dp),
        contentAlignment = Alignment.Center
    ) {
        // Back (left) speech bubble - positioned top-left
        SpeechBubbleShape(
            color = backBubbleColor,
            modifier = Modifier
                .size(width = 90.dp, height = 70.dp)
                .align(Alignment.TopStart)
        )

        // Front (right) speech bubble - positioned bottom-right, overlapping
        SpeechBubbleShape(
            color = frontBubbleColor,
            flipped = true,
            modifier = Modifier
                .size(width = 90.dp, height = 70.dp)
                .align(Alignment.BottomEnd)
        )
    }
}

@Composable
 fun SpeechBubbleShape(
    color: Color,
    flipped: Boolean = false,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val cornerRadius = 14.dp.toPx()
        val tailSize = 16.dp.toPx()
        val bodyHeight = size.height - tailSize

        val path = Path().apply {
            val roundRect = RoundRect(
                left = 0f,
                top = 0f,
                right = size.width,
                bottom = bodyHeight,
                cornerRadius = CornerRadius(cornerRadius, cornerRadius)
            )
            addRoundRect(roundRect)

            if (!flipped) {
                moveTo(tailSize, bodyHeight)
                lineTo(0f, size.height)
                lineTo(tailSize * 1.8f, bodyHeight)
                close()
            } else {
                moveTo(size.width - tailSize * 1.8f, bodyHeight)
                lineTo(size.width, size.height)
                lineTo(size.width - tailSize, bodyHeight)
                close()
            }
        }

        drawPath(path = path, color = color)
    }
}

@Composable
private fun UnderlineLoader(visible: Boolean) {
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "underlineAlpha"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.graphicsLayer(alpha = alpha)
    ) {
        // Top line - longer
        Box(
            modifier = Modifier
                .width(180.dp)
                .height(3.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color(0xFF2D6FD1))
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Bottom line - shorter
        Box(
            modifier = Modifier
                .width(140.dp)
                .height(3.dp)
                .clip(androidx.compose.foundation.shape.RoundedCornerShape(2.dp))
                .background(Color(0xFF2D6FD1))
        )

        Spacer(modifier = Modifier.height(90.dp))

        Text(
            text = "Let's Talk",
            color = Color(0xFF2D6FD1),
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            fontSize = 30.sp
        )
    }
}