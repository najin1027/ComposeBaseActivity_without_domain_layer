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
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.base.R
import com.example.base.ui.navigation.AppRoute.MAIN
import com.example.base.ui.theme.ComposeBaseProjectTheme
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onNavigateToMain: () -> Unit ,
                 viewModel : SplashViewModel = hiltViewModel()) {

    LaunchedEffect(Unit) {
        viewModel.effectChannel.collect { effect ->
            when (effect) {
                is SplashContract.SplashEffect.NavigateToMain -> {
                    onNavigateToMain()
                }
            }
        }
    }


    BackHandler(enabled = true) {

    }


    SplashScreenContent()
}

@Composable
fun SplashScreenContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {

        Text("Splash" , fontSize = 60.sp)
    }
}


@Preview
@Composable
fun SplashPreview() {
    ComposeBaseProjectTheme {
        SplashScreenContent()
    }
}
