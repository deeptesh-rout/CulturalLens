package com.qamar.culturallens.presentation.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.qamar.culturallens.theme.CulturalLensTheme
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SplashScreen(
    onFinished: () -> Unit = {}
) {
    var reveal by remember { mutableStateOf(false) }
    val finishedCallback by rememberUpdatedState(onFinished)

    LaunchedEffect(Unit) {
        delay(220)
        reveal = true
        delay(3000)
        finishedCallback()
    }

    val subtitlePulse = rememberInfiniteTransition(label = "subtitlePulse")
    val subtitleAlpha by subtitlePulse.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "subtitleAlpha"
    )
    val subtitleLift by subtitlePulse.animateFloat(
        initialValue = 0f,
        targetValue = -10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "subtitleLift"
    )

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedVisibility(
            visible = reveal,
            enter = fadeIn(tween(durationMillis = 850)) + slideInVertically(
                initialOffsetY = { it / 2 },
                animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing)
            )
        ) {
            Text(
                text = "CultureLens",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        AnimatedVisibility(
            visible = reveal,
            enter = fadeIn(tween(durationMillis = 900, delayMillis = 150)) + slideInVertically(
                initialOffsetY = { it / 3 },
                animationSpec = tween(
                    durationMillis = 900,
                    delayMillis = 150,
                    easing = FastOutSlowInEasing
                )
            )
        ) {
            Text(
                "Your pocket guide to the world's wonders!",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Light,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = subtitleAlpha),
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    translationY = subtitleLift
                }
            )
        }
    }
}

@Preview
@Composable
private fun SplashPreview() {
    CulturalLensTheme {
        SplashScreen()
    }
}