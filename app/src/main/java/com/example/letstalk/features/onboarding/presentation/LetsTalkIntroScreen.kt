package com.example.letstalk.features.onboarding.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LetsTalkIntroScreen(
    modifier: Modifier = Modifier,
    onGetStarted: () -> Unit
) {
    val isDark = isSystemInDarkTheme()

    val backgroundColor = if (isDark) Color(0xFF242424) else Color.White
    val primaryBlue = Color(0xFF29B6F6)
    val titleColor = if (isDark) Color(0xFFEAF8FF) else Color(0xFF0B5EA8)
    val textColor = if (isDark) Color(0xFFEAF8FF) else Color(0xFF0B5EA8)
    val versionColor = if (isDark) Color(0xFF3CC7FF) else Color(0xFF2D6FD1)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 28.dp, vertical = 32.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.padding(top = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ChatBubbleMiniLogo()

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "Lets Talk",
                    color = titleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }

            Spacer(Modifier.weight(1f))

            Box(
                modifier = Modifier.size(170.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stroke = 9.dp.toPx()
                    val tailSize = 34.dp.toPx()

                    val path = Path().apply {
                        addOval(
                            androidx.compose.ui.geometry.Rect(
                                left = stroke,
                                top = stroke,
                                right = size.width - stroke,
                                bottom = size.height - stroke - 8.dp.toPx()
                            )
                        )
                        moveTo(45.dp.toPx(), size.height - 40.dp.toPx())
                        lineTo(20.dp.toPx(), size.height - 6.dp.toPx())
                        lineTo(66.dp.toPx(), size.height - 22.dp.toPx())
                    }

                    drawPath(
                        path = path,
                        color = primaryBlue,
                        style = Stroke(
                            width = stroke,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Stay Connected",
                        color = textColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Stay Chatting",
                        color = textColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            Text(
                text = "version 1.0.0",
                color = versionColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}

@Composable
private fun ChatBubbleMiniLogo() {
    Box(
        modifier = Modifier.size(width = 42.dp, height = 30.dp),
        contentAlignment = Alignment.Center
    ) {
        SpeechBubbleShape(
            color = Color(0xFF29B6F6),
            modifier = Modifier
                .size(width = 28.dp, height = 22.dp)
                .align(Alignment.TopStart)
        )

        SpeechBubbleShape(
            color = Color.White,
            flipped = true,
            modifier = Modifier
                .size(width = 28.dp, height = 22.dp)
                .align(Alignment.BottomEnd)
        )
    }
}