package com.example.letstalk.features.onboarding

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.letstalk.features.onboarding.presentation.FirstGetStartedScreen
import com.example.letstalk.features.onboarding.presentation.FourthGetStartedScreen
import com.example.letstalk.features.onboarding.presentation.LetsTalkIntroScreen
import com.example.letstalk.features.onboarding.presentation.OnboardingLoadingScreen
import com.example.letstalk.features.onboarding.presentation.SecondGetStartedScreen
import com.example.letstalk.features.onboarding.presentation.ThirdGetStartedScreen
import com.example.letstalk.features.onboarding.presentation.signup.SignUpScreen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

sealed class OnboardingRoute {
    object Loading : OnboardingRoute()
    object Intro: OnboardingRoute()
    object FirstGetStarted : OnboardingRoute()
    object SecondGetStarted : OnboardingRoute()
    object ThirdGetStarted : OnboardingRoute()
    object FourthGetStarted : OnboardingRoute()
    object SignUp            : OnboardingRoute()
}

@Composable
fun OnboardingScreen(
    onOnboardingComplete: () -> Unit, // Called when user finishes onboarding
    modifier: Modifier = Modifier
) {
    var currentRoute by remember { mutableStateOf<OnboardingRoute>(OnboardingRoute.Loading) }

    // Auto-navigate from loading to pages after animation completes
    LaunchedEffect(Unit) {
        delay(3600.milliseconds)
        currentRoute = OnboardingRoute.Intro
    }

    LaunchedEffect(currentRoute) {
        if (currentRoute is OnboardingRoute.Intro) {
            delay(2500.milliseconds)
            currentRoute = OnboardingRoute.FirstGetStarted
        }
    }

    when (currentRoute) {
        is OnboardingRoute.Loading -> {
            OnboardingLoadingScreen(modifier = modifier)
        }
        is OnboardingRoute.Intro -> {
            LetsTalkIntroScreen(
                modifier = modifier,
                onGetStarted = {
                    currentRoute = OnboardingRoute.FirstGetStarted
                }
            )
        }
        is OnboardingRoute.FirstGetStarted -> {
            FirstGetStartedScreen(
                modifier = modifier,
                onGetStarted = {
                    currentRoute = OnboardingRoute.SignUp
                },
                onSkip = onOnboardingComplete,
                onNext = {
                    currentRoute = OnboardingRoute.SecondGetStarted
                }
            )
        }

        is OnboardingRoute.SecondGetStarted -> {
            SecondGetStartedScreen(
                modifier = modifier,
                onGetStarted = {
                    currentRoute = OnboardingRoute.SignUp
                },
                onSkip = onOnboardingComplete,
                onNext = {
                    currentRoute = OnboardingRoute.ThirdGetStarted
                }
            )
        }

        is OnboardingRoute.ThirdGetStarted -> {
            ThirdGetStartedScreen(
                modifier = modifier,
                onGetStarted = {
                    currentRoute = OnboardingRoute.FourthGetStarted
                },
                onSkip = onOnboardingComplete,
                onNext = {
                    currentRoute = OnboardingRoute.FourthGetStarted
                }
            )
        }

        is OnboardingRoute.FourthGetStarted -> {
            FourthGetStartedScreen(
                modifier = modifier,
                onGetStarted = {
                    currentRoute = OnboardingRoute.Intro
                },
                onSkip = onOnboardingComplete,
                onNext = {
                    currentRoute = OnboardingRoute.Intro
                }
            )
        }

        is OnboardingRoute.SignUp -> {
            SignUpScreen(
                modifier = modifier,
                onLoginClick = onOnboardingComplete,
                onSignUpComplete = onOnboardingComplete
            )
        }
    }
}