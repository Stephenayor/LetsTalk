package com.example.letstalk.features.onboarding.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun OnboardingPeopleIllustration(
    modifier: Modifier = Modifier,
    isDark: Boolean
) {
    Canvas(modifier = modifier) {
        val blue = Color(0xFF29B6F6)
        val navy = if (isDark) Color(0xFF4B4B68) else Color(0xFF2D2D44)
        val muted = if (isDark) Color(0xFF7A7A9A) else Color(0xFFC6C6D2)

        val centerY = size.height * 0.55f
        val leftX = size.width * 0.25f
        val rightX = size.width * 0.75f
        val midX = size.width * 0.50f

        drawLine(navy, Offset(size.width * 0.18f, centerY), Offset(size.width * 0.82f, centerY), 2.dp.toPx())

        drawRoundRect(
            color = blue,
            topLeft = Offset(size.width * 0.34f, size.height * 0.18f),
            size = Size(size.width * 0.22f, size.height * 0.18f),
            cornerRadius = CornerRadius(4.dp.toPx())
        )

        drawCircle(navy, radius = 8.dp.toPx(), center = Offset(leftX, size.height * 0.40f))
        drawLine(navy, Offset(leftX, size.height * 0.48f), Offset(leftX, size.height * 0.68f), 5.dp.toPx())
        drawLine(navy, Offset(leftX, size.height * 0.54f), Offset(leftX - 18.dp.toPx(), size.height * 0.62f), 4.dp.toPx())
        drawLine(navy, Offset(leftX, size.height * 0.68f), Offset(leftX - 12.dp.toPx(), size.height * 0.84f), 4.dp.toPx())
        drawLine(navy, Offset(leftX, size.height * 0.68f), Offset(leftX + 14.dp.toPx(), size.height * 0.84f), 4.dp.toPx())

        drawCircle(muted, radius = 9.dp.toPx(), center = Offset(midX, size.height * 0.58f))
        drawRoundRect(
            color = blue,
            topLeft = Offset(midX - 38.dp.toPx(), size.height * 0.66f),
            size = Size(76.dp.toPx(), 10.dp.toPx()),
            cornerRadius = CornerRadius(6.dp.toPx())
        )

        drawCircle(navy, radius = 8.dp.toPx(), center = Offset(rightX, size.height * 0.38f))
        drawLine(navy, Offset(rightX, size.height * 0.46f), Offset(rightX, size.height * 0.66f), 5.dp.toPx())
        drawLine(navy, Offset(rightX, size.height * 0.52f), Offset(rightX - 22.dp.toPx(), size.height * 0.45f), 4.dp.toPx())
        drawLine(navy, Offset(rightX, size.height * 0.66f), Offset(rightX - 14.dp.toPx(), size.height * 0.82f), 4.dp.toPx())
        drawLine(navy, Offset(rightX, size.height * 0.66f), Offset(rightX + 12.dp.toPx(), size.height * 0.82f), 4.dp.toPx())
    }
}