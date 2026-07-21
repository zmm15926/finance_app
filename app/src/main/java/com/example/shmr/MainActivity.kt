package com.example.shmr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.shmr.presentation.AnimatedScreen
import com.example.shmr.ui.theme.ShmrTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShmrTheme {
                var showSplashScreen by remember { mutableStateOf(true) }
                if (showSplashScreen) {
                    AnimatedScreen(
                        onAnimationFinished = {
                            showSplashScreen = false
                        }
                    )
                } else {
                    AppNavigation()
                }
            }
        }
    }
}

