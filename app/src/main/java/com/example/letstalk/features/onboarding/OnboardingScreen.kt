package com.example.letstalk.features.onboarding

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.letstalk.features.onboarding.presentation.FirstGetStartedScreen
import com.example.letstalk.features.onboarding.presentation.LetsTalkIntroScreen
import com.example.letstalk.features.onboarding.presentation.OnboardingLoadingScreen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

sealed class OnboardingRoute {
    object Loading : OnboardingRoute()
    object Intro: OnboardingRoute()
    object Pages : OnboardingRoute()  // Your actual onboarding pages later
}

@Composable
fun OnboardingScreen(
    onOnboardingComplete: () -> Unit, // Called when user finishes onboarding
    modifier: Modifier = Modifier
) {
    var currentRoute by remember { mutableStateOf<OnboardingRoute>(OnboardingRoute.Loading) }

    // Auto-navigate from loading to pages after animation completes
    LaunchedEffect(Unit) {
        delay(4600.milliseconds)
        currentRoute = OnboardingRoute.Intro
    }

    LaunchedEffect(currentRoute) {
        if (currentRoute is OnboardingRoute.Intro) {
            delay(2500.milliseconds)
            currentRoute = OnboardingRoute.Pages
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
                    currentRoute = OnboardingRoute.Pages
                }
            )
        }
        is OnboardingRoute.Pages -> {
            FirstGetStartedScreen(
                modifier = modifier,
                onGetStarted = onOnboardingComplete,
                onSkip = onOnboardingComplete,
                onNext = onOnboardingComplete
            )
        }
    }
}