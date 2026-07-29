package com.example.letstalk.features.onboarding.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.letstalk.R

@Composable
fun FirstGetStartedScreen(
    modifier: Modifier = Modifier,
    onGetStarted: () -> Unit,
    onSkip: () -> Unit,
    onNext: () -> Unit
) {
    val isDark = isSystemInDarkTheme()

    val backgroundColor = if (isDark) Color(0xFF242424) else Color.White
    val primaryBlue = Color(0xFF29B6F6)
    val darkBottom = Color(0xFF073B70)
    val titleColor = if (isDark) primaryBlue else Color(0xFF1E6FC8)
    val bodyColor = if (isDark) Color(0xFF8DDCFF) else Color(0xFF2D6FD1)
    val bottomColor = if (isDark) darkBottom else Color(0xFFD6F3FF)
    val waveColor = if (isDark) Color(0xFF2F2F3A) else Color(0xFFEAF9FF)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(102.dp))

//            OnboardingPeopleIllustration(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(170.dp),
//                isDark = isDark
//            )

            Image(
                painter = painterResource(id = R.drawable.group_chatting),
                contentDescription = "Group chatting illustration",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(68.dp))

            Text(
                text = "Group Chatting",
                color = titleColor,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Connect with multiple members in\ngroup chats.",
                color = bodyColor,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )

            Spacer(Modifier.weight(1f))
        }

        Canvas(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(270.dp)
        ) {
            val wavePath = Path().apply {
                moveTo(0f, size.height * 0.25f)
                cubicTo(
                    size.width * 0.25f,
                    size.height * 0.48f,
                    size.width * 0.65f,
                    size.height * 0.48f,
                    size.width,
                    size.height * 0.25f
                )
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }

            drawPath(wavePath, waveColor)

            val bottomPath = Path().apply {
                moveTo(0f, size.height * 0.46f)
                cubicTo(
                    size.width * 0.25f,
                    size.height * 0.68f,
                    size.width * 0.65f,
                    size.height * 0.68f,
                    size.width,
                    size.height * 0.46f
                )
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }

            drawPath(bottomPath, bottomColor)
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 28.dp, vertical = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onGetStarted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryBlue)
            ) {
                Text(
                    text = "Get started",
                    color = Color.White,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(28.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onSkip) {
                    Text(
                        text = "Skip",
                        color = primaryBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(Modifier.weight(1f))

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    repeat(4) { index ->
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(
                                    if (index == 0) primaryBlue else primaryBlue.copy(alpha = 0.35f)
                                )
                        )
                    }
                }

                Spacer(Modifier.weight(1f))

                TextButton(
                    onClick = onNext,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(
                            if (isDark) Color(0xFFB9EEFF) else Color(0xFFBDEEFF)
                        )
                ) {
                    Text(
                        text = "Next",
                        color = Color(0xFF14679F),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}