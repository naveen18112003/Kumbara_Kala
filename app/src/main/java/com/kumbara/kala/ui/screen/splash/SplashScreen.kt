package com.kumbara.kala.ui.screen.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kumbara.kala.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    viewModel: SplashViewModel = hiltViewModel(),
    onNavigateToLanguage: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToOnboarding: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    val scale = remember { Animatable(0.3f) }
    val alpha = remember { Animatable(0f) }
    val subtitleAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        scale.animateTo(1f, animationSpec = tween(800, easing = EaseOutBack))
        alpha.animateTo(1f, animationSpec = tween(600))
        subtitleAlpha.animateTo(1f, animationSpec = tween(500))
        delay(500)
    }

    LaunchedEffect(uiState.destination) {
        if (!uiState.isLoading) {
            delay(1500)
            when (uiState.destination) {
                SplashDestination.LANGUAGE -> onNavigateToLanguage()
                SplashDestination.ONBOARDING -> onNavigateToOnboarding()
                SplashDestination.HOME -> onNavigateToHome()
                SplashDestination.LOADING -> {}
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(GradientWarmStart, GradientTerracottaEnd, EarthOchre)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // App icon / logo text
            Text(
                text = "🏺",
                fontSize = 80.sp,
                modifier = Modifier.scale(scale.value).alpha(alpha.value)
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Kumbara-Kala",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 36.sp,
                    color = EarthCream
                ),
                modifier = Modifier.alpha(alpha.value)
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "ಕುಂಬಾರ-ಕಲಾ",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = Terracotta100,
                    fontWeight = FontWeight.Normal
                ),
                modifier = Modifier.alpha(subtitleAlpha.value)
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Artisan Stories, Digital Markets",
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = EarthCream.copy(alpha = 0.8f)
                ),
                modifier = Modifier.alpha(subtitleAlpha.value)
            )
        }
    }
}
