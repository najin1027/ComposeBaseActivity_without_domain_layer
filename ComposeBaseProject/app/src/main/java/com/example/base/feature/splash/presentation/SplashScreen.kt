package com.example.base.feature.splash.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.base.R
import com.example.base.ui.theme.ComposeBaseProjectTheme
import kotlinx.coroutines.launch

@Composable
fun SplashScreen() {
    val scope = rememberCoroutineScope()
    val alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.9f) } // 90% → 100%

    LaunchedEffect(Unit) {
        // 페이드인 & 살짝 확대
        scope.launch { alpha.animateTo(1f, tween(600, easing = FastOutSlowInEasing)) }
        scope.launch { scale.animateTo(1f, tween(800, easing = FastOutSlowInEasing)) }
    }

    // 시스템 뒤로가기로 스플래시에서 바로 종료되는 것 방지(선택)
    BackHandler(enabled = true) { /* 무시 */ }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {

    }
}


@Preview
@Composable
fun SplashPreview() {
    ComposeBaseProjectTheme {
        SplashScreen()
    }
}
