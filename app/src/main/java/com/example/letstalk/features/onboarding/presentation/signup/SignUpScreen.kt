package com.example.letstalk.features.onboarding.presentation.signup

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.*
import kotlinx.coroutines.delay
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Icon
import androidx.compose.ui.Modifier


private val BluePrimary    = Color(0xFF2979FF)
private val BlueDeep       = Color(0xFF1565C0)
private val BlueLight      = Color(0xFFBBDEFB)
private val BlueAccent     = Color(0xFF40C4FF)
private val ErrorRed       = Color(0xFFEF5350)
private val SuccessGreen   = Color(0xFF66BB6A)
private val DarkSurface    = Color(0xFF0D1B2A)
private val DarkCard       = Color(0xFF112236)
private val DarkCardAlt    = Color(0xFF152A40)
private val LightSurface   = Color(0xFFF0F7FF)
private val LightCard      = Color(0xFFFFFFFF)

//Sealed nav for Sign Up sub-flow
sealed class SignUpRoute {
    object Phone    : SignUpRoute()
    data class Otp(val phoneNumber: String) : SignUpRoute()
    object Profile  : SignUpRoute()
}



@Composable
fun SignUpScreen(
    onLoginClick: () -> Unit,
    onSignUpComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var route by remember { mutableStateOf<SignUpRoute>(SignUpRoute.Phone) }
    var phoneNumber by remember { mutableStateOf("") }

    AnimatedContent(
        targetState = route,
        transitionSpec = {
            slideInHorizontally { it } + fadeIn() togetherWith
                    slideOutHorizontally { -it } + fadeOut()
        },
        modifier = modifier,
        label = "signUpNav"
    ) { current ->
        when (current) {
            is SignUpRoute.Phone -> PhoneEntryScreen(
                onLoginClick = onLoginClick,
                onNext = { phone ->
                    phoneNumber = phone
                    route = SignUpRoute.Otp(phone)
                }
            )
            is SignUpRoute.Otp -> OtpScreen(
                phoneNumber = current.phoneNumber,
                onLoginClick = onLoginClick,
                onVerified = { route = SignUpRoute.Profile }
            )
            is SignUpRoute.Profile -> ProfileScreen(
                onLoginClick = onLoginClick,
                onComplete = onSignUpComplete
            )
        }
    }
}

// Shared wave header
@Composable
private fun SignUpHeader(
    title: String,
    subtitle: String? = null,
    subtitleExtra: String? = null,
    onLoginClick: () -> Unit,
    headerContent: @Composable BoxScope.() -> Unit = {}
) {
    val isDark = isSystemInDarkTheme()
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .padding(top = 16.dp)
    ) {
        // Gradient background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(BlueDeep, BluePrimary)
                    )
                )
        )

        // Decorative wave circles (bottom of header)
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawWaveDecoration(size)
        }

        // Login pill button
        Box(
            modifier = Modifier
                .padding(start = 20.dp, top = 20.dp)
                .align(Alignment.TopStart)
                .clip(RoundedCornerShape(50))
                .background(Color.White.copy(alpha = if (isDark) 0.12f else 0.22f))
                .clickable(onClick = onLoginClick)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("← ", color = Color.White, fontSize = 13.sp)
                Text(
                    "Login",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
            }
        }

        // Register label
        Text(
            "Sign Up",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(end = 24.dp, top = 22.dp)
        )

        // Title block
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 28.dp, bottom = 32.dp)
        ) {
            Text(
                title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                lineHeight = 26.sp
            )
            if (subtitle != null) {
                Spacer(Modifier.height(4.dp))
                Text(subtitle, color = BlueLight, fontSize = 13.sp)
            }
            if (subtitleExtra != null) {
                Text(subtitleExtra, color = BlueAccent, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
        }

        // Extra content (avatar, etc.)
        headerContent()
    }
}

// Wave decoration drawn in Canvas
private fun DrawScope.drawWaveDecoration(canvasSize: Size) {
    val cx = canvasSize.width / 2f
    val cy = canvasSize.height + canvasSize.height * 0.3f
    // Large translucent circle
    drawCircle(
        color = Color.White.copy(alpha = 0.06f),
        radius = canvasSize.width * 0.85f,
        center = Offset(cx * 0.3f, cy)
    )
    // Smaller circle offset
    drawCircle(
        color = Color.White.copy(alpha = 0.04f),
        radius = canvasSize.width * 0.65f,
        center = Offset(cx * 1.6f, cy * 0.8f)
    )
    // Wave arc at bottom
    val path = Path().apply {
        moveTo(0f, canvasSize.height * 0.72f)
        cubicTo(
            canvasSize.width * 0.3f, canvasSize.height * 0.95f,
            canvasSize.width * 0.7f, canvasSize.height * 0.55f,
            canvasSize.width, canvasSize.height * 0.78f
        )
        lineTo(canvasSize.width, canvasSize.height)
        lineTo(0f, canvasSize.height)
        close()
    }
    drawPath(path, Color.White.copy(alpha = 0.08f))
}

// Card wrapper
@Composable
private fun SignUpCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val isDark = isSystemInDarkTheme()
    val bg = if (isDark) DarkCard else LightCard
    val surface = if (isDark) DarkSurface else LightSurface

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            content()
        }
    }
}

// Phone Entry
@Composable
private fun PhoneEntryScreen(
    onLoginClick: () -> Unit,
    onNext: (String) -> Unit
) {
    val isDark = isSystemInDarkTheme()
    var phoneDigits by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    val isValid = phoneDigits.length >= 8

    SignUpCard {
        SignUpHeader(
            title = "Enter your\nmobile phone",
            onLoginClick = onLoginClick
        )

        Spacer(Modifier.height(28.dp))

        Text(
            "You will get a code via sms.",
            fontSize = 14.sp,
            color = if (isDark) Color.White.copy(alpha = 0.6f) else Color.Black.copy(alpha = 0.55f)
        )

        Spacer(Modifier.height(20.dp))

        // Phone field row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Country pill
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(BluePrimary.copy(alpha = 0.10f))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🇬🇧", fontSize = 18.sp)
                Spacer(Modifier.width(4.dp))
                Text(
                    "∨",
                    color = if (isDark) Color.White else Color.Black,
                    fontSize = 11.sp
                )
            }

            Spacer(Modifier.width(10.dp))

            // +44 label
            Text(
                "(+44)",
                color = BluePrimary,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )

            Spacer(Modifier.width(8.dp))

            // Phone input
            BasicTextField(
                value = phoneDigits,
                onValueChange = { if (it.length <= 11) phoneDigits = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                textStyle = TextStyle(
                    fontSize = 16.sp,
                    color = if (isDark) Color.White else Color.Black,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.5.sp
                ),
                singleLine = true,
                modifier = Modifier.weight(1f),
                decorationBox = { inner ->
                    Column {
                        Box {
                            if (phoneDigits.isEmpty()) {
                                Text(
                                    "00 00000 0000",
                                    color = if (isDark) Color.White.copy(0.3f) else Color.Black.copy(0.3f),
                                    fontSize = 16.sp,
                                    letterSpacing = 1.5.sp
                                )
                            }
                            inner()
                        }
                        Spacer(Modifier.height(4.dp))
                        Divider(
                            color = if (phoneDigits.isNotEmpty()) BluePrimary
                            else if (isDark) Color.White.copy(0.2f)
                            else Color.Black.copy(0.2f),
                            thickness = 1.5.dp
                        )
                    }
                }
            )
        }

        Spacer(Modifier.height(24.dp))

        // Remember me + Next row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = BluePrimary,
                    uncheckedColor = if (isDark) Color.White.copy(0.4f) else Color.Black.copy(0.35f)
                )
            )
            Spacer(Modifier.width(6.dp))
            Text(
                "Remember me",
                fontSize = 14.sp,
                color = if (isDark) Color.White.copy(0.7f) else Color.Black.copy(0.6f)
            )
            Spacer(Modifier.weight(1f))
            NextFab(enabled = isValid) { onNext("20 1234 5629") }
        }

        Spacer(Modifier.height(40.dp))
    }
}

//  OTP
@Composable
private fun OtpScreen(
    phoneNumber: String,
    onLoginClick: () -> Unit,
    onVerified: () -> Unit
) {
    val isDark = isSystemInDarkTheme()
    val otpLength = 4
    val digits = remember { mutableStateListOf("", "", "", "") }
    var secondsLeft by remember { mutableIntStateOf(45) }
    var isError by remember { mutableStateOf(false) }
    val filled = digits.all { it.isNotEmpty() }

    // Countdown timer
    LaunchedEffect(secondsLeft) {
        if (secondsLeft > 0) {
            delay(1000L)
            secondsLeft--
        }
    }

    SignUpCard {
        SignUpHeader(
            title = "Enter OTP Code",
            subtitle = "Sent to : (+44) $phoneNumber",
            onLoginClick = onLoginClick
        )

        Spacer(Modifier.height(32.dp))

        // Timer row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 28.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Timer,
                contentDescription = null,
                tint = if (isDark) Color.White.copy(0.5f) else Color.Black.copy(0.4f),
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(6.dp))
            val mm = secondsLeft / 60
            val ss = secondsLeft % 60
            Text(
                "%02d : %02d".format(mm, ss),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = if (isDark) Color.White else Color.Black
            )
            Spacer(Modifier.width(12.dp))
            Text(
                "Resend Code",
                fontSize = 13.sp,
                color = if (secondsLeft == 0) BluePrimary else Color.Gray,
                textDecoration = if (secondsLeft == 0) TextDecoration.Underline else TextDecoration.None,
                modifier = Modifier.clickable(enabled = secondsLeft == 0) {
                    secondsLeft = 45
                    digits.fill("")
                    isError = false
                }
            )
        }

        Spacer(Modifier.height(32.dp))

        // 4-digit OTP boxes — stylish underline style
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 36.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            digits.forEachIndexed { index, digit ->
                OtpDigitBox(
                    digit = digit,
                    isFocused = digit.isEmpty() && digits.take(index).all { it.isNotEmpty() },
                    isError = isError,
                    isDark = isDark,
                    onDigitChange = { newVal ->
                        isError = false
                        when {
                            newVal.isEmpty() -> digits[index] = ""
                            newVal.length == 1 -> {
                                digits[index] = newVal
                                // auto-advance handled by BasicTextField
                            }
                            newVal.length == otpLength -> {
                                // paste all at once
                                newVal.take(otpLength).forEachIndexed { i, c ->
                                    if (i < digits.size) digits[i] = c.toString()
                                }
                            }
                        }
                    }
                )
            }
        }

        // Error label
        AnimatedVisibility(visible = isError) {
            Text(
                "Code Invalid",
                color = ErrorRed,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 10.dp)
            )
        }

        Spacer(Modifier.height(32.dp))

        // Verify button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp),
            horizontalArrangement = Arrangement.End
        ) {
            NextFab(enabled = filled) {
                // Simulate: wrong code = error, right = proceed
                val code = digits.joinToString("")
                if (code == "1256") onVerified()
                else isError = true
            }
        }

        Spacer(Modifier.height(40.dp))
    }
}

@Composable
private fun OtpDigitBox(
    digit: String,
    isFocused: Boolean,
    isError: Boolean,
    isDark: Boolean,
    onDigitChange: (String) -> Unit
) {
    val lineColor = when {
        isError -> ErrorRed
        digit.isNotEmpty() -> BluePrimary
        isFocused -> BlueAccent
        else -> if (isDark) Color.White.copy(0.25f) else Color.Black.copy(0.25f)
    }

    val scale by animateFloatAsState(
        targetValue = if (digit.isNotEmpty()) 1.05f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "otpScale"
    )

    BasicTextField(
        value = digit,
        onValueChange = onDigitChange,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.NumberPassword,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        textStyle = TextStyle(
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = if (isError) ErrorRed else if (isDark) Color.White else Color.Black
        ),
        modifier = Modifier
            .width(52.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale),
        decorationBox = { inner ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.height(44.dp)
                ) {
                    inner()
                }
                Spacer(Modifier.height(4.dp))
                Divider(
                    color = lineColor,
                    thickness = if (isFocused || digit.isNotEmpty()) 2.5.dp else 1.5.dp
                )
            }
        }
    )
}

//Profile / Username
@Composable
private fun ProfileScreen(
    onLoginClick: () -> Unit,
    onComplete: () -> Unit
) {
    val isDark = isSystemInDarkTheme()
    var name by remember { mutableStateOf("") }
    val isValid = name.trim().length >= 2

    SignUpCard {
        // Header with avatar overlay
        Box {
            SignUpHeader(
                title = "",
                onLoginClick = onLoginClick
            )

            // Avatar circle centered, overlapping bottom of header
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .align(Alignment.BottomCenter)
                    .offset(y = 48.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(BlueAccent.copy(0.6f), BluePrimary.copy(0.4f))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Default avatar icon
                Canvas(modifier = Modifier.size(60.dp)) {
                    // Head circle
                    drawCircle(
                        color = Color.White.copy(0.9f),
                        radius = size.minDimension * 0.28f,
                        center = Offset(size.width / 2f, size.height * 0.35f)
                    )
                    // Body arc
                    val bodyPath = Path().apply {
                        addOval(
                            Rect(
                                center = Offset(size.width / 2f, size.height * 0.85f),
                                radius = size.minDimension * 0.36f
                            )
                        )
                    }
                    drawPath(bodyPath, Color.White.copy(0.9f))
                }
            }

            // Edit pencil badge
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .align(Alignment.BottomCenter)
                    .offset(x = 34.dp, y = 42.dp)
                    .clip(CircleShape)
                    .background(BlueDeep)
                    .clickable { /* open image picker */ },
                contentAlignment = Alignment.Center
            ) {
                Text("✏", fontSize = 13.sp)
            }
        }

        Spacer(Modifier.height(68.dp)) // space for avatar overflow

        // Name field
        Column(modifier = Modifier.padding(horizontal = 28.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = if (isDark) Color.White.copy(0.5f) else Color.Black.copy(0.4f),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(10.dp))
                BasicTextField(
                    value = name,
                    onValueChange = { name = it },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Done
                    ),
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 16.sp,
                        color = if (isDark) Color.White else Color.Black
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    decorationBox = { inner ->
                        Column {
                            Box {
                                if (name.isEmpty()) {
                                    Text(
                                        "Your Name",
                                        color = if (isDark) Color.White.copy(0.3f) else Color.Black.copy(0.3f),
                                        fontSize = 16.sp
                                    )
                                }
                                inner()
                            }
                            Spacer(Modifier.height(4.dp))
                            Divider(
                                color = if (name.isNotEmpty()) BluePrimary
                                else if (isDark) Color.White.copy(0.2f)
                                else Color.Black.copy(0.2f),
                                thickness = 1.5.dp
                            )
                        }
                    }
                )
            }
        }

        Spacer(Modifier.height(36.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp),
            horizontalArrangement = Arrangement.End
        ) {
            NextFab(enabled = isValid, onClick = onComplete)
        }

        Spacer(Modifier.height(40.dp))
    }
}

// ─── Shared FAB "→" button ────────────────────────────────────────────────
@Composable
private fun NextFab(
    enabled: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.92f,
        label = "fabScale"
    )
    Box(
        modifier = Modifier
            .size(52.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .clip(CircleShape)
            .background(
                if (enabled)
                    Brush.linearGradient(listOf(BluePrimary, BlueAccent))
                else
                    Brush.linearGradient(
                        listOf(Color.Gray.copy(0.3f), Color.Gray.copy(0.3f))
                    )
            )
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "→",
            color = if (enabled) Color.White else Color.Gray,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}