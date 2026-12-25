package com.kabo.a24_makany.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kabo.a24_makany.R
import com.kabo.a24_makany.ui.theme.Accent
import com.kabo.a24_makany.ui.theme.onSecondary
import com.kabo.a24_makany.ui.theme.Primary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    var showText by remember { mutableStateOf(false) }

    val logoScale by animateFloatAsState(
        targetValue = if (showText) 1f else 0.84f,
        animationSpec = tween(
            durationMillis = 750,
            easing = FastOutSlowInEasing
        ),
        label = "logoScale"
    )

    LaunchedEffect(Unit) {
        delay(350)
        showText = true
        delay(1450)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F5EA)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.saved),
                contentDescription = "Makany logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(248.dp)
                    .scale(logoScale)
            )

            Spacer(modifier = Modifier.height(22.dp))

            AnimatedVisibility(
                visible = showText,
                enter = fadeIn(animationSpec = tween(550)) +
                    slideInVertically(
                        initialOffsetY = { it / 4 },
                        animationSpec = tween(550, easing = FastOutSlowInEasing)
                    )
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Makany",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.4.sp,
                        color = Primary
                    )

                    Box(
                        modifier = Modifier
                            .width(36.dp)
                            .height(3.dp)
                            .background(
                                color = Accent,
                                shape = RoundedCornerShape(50)
                            )
                    )

                    Text(
                        text = "Save Your Favourite Place.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = onSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}